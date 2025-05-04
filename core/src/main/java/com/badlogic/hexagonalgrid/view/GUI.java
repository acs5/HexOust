package com.badlogic.hexagonalgrid.view;

import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.hexagonalgrid.FractionalHexCube;
import com.badlogic.hexagonalgrid.HexOust;
import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.Point;
import com.badlogic.hexagonalgrid.controller.Controller;
import com.badlogic.hexagonalgrid.model.Board;
import com.badlogic.hexagonalgrid.model.HexCell;
import com.badlogic.hexagonalgrid.model.Piece;
import static com.badlogic.hexagonalgrid.view.MainMenuScreen.backgroundMusic;

/**
 * Main in‑game screen.
 *
 * <ul>
 *   <li>Draws the hex map, pieces.</li>
 *   <li>Forwards player input to the {@link Controller}.</li>
 *   <li>Cleans up every resources when the screen is disposed.</li>
 * </ul>
 */
public class GUI implements Screen {

    //class objects
    private HexOust game;
    private Controller controller;
    private Layout layout;
    private Board board;

    //Map
    private TiledMap tiledMap;
    private HexagonalTiledMapRenderer renderer;

    //Textures
    private Texture warlock,monster, warlockTurn, monsterTurn ;
    private Texture background,gameOverPng, exitTexture;

    //Cameras & Viewports
    private OrthographicCamera camera  = new OrthographicCamera();
    private OrthographicCamera bgCamera = new OrthographicCamera();;
    private FitViewport bgViewport;
    private FitViewport viewport;

    //Background batch
    private SpriteBatch bgBatch; // own batch for background; we reuse game.batch for rest

    //Ui for exit Button
    private Stage uiStage;
    private Image exitImage;

    public boolean gameOver = false;
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    /**
     * Sets up cameras, viewports and game‑logic helpers.
     * @param game reference to the {@link HexOust} root, gives us the shared SpriteBatch
     */
    public GUI( HexOust game) {
        this.game = game;

        float display_x = Gdx.graphics.getWidth();
        float display_y = Gdx.graphics.getHeight();

        //Background viewport and camera used to fill background
        bgViewport = new FitViewport(display_x, display_y, bgCamera);
        bgCamera.setToOrtho(false,display_x, display_y);
        bgCamera.update();

        //Board viewport and camera used to place board and pieces and used to center it with the screen
        viewport = new FitViewport(display_x,display_y, camera);
        camera.setToOrtho(false, display_x, display_y );
        camera.update();

        board = new Board(game, this);
        layout = new Layout( Layout.flat, new Point(30.5, 32), new Point(305,385));
        controller = new Controller(camera, layout, game, this);

    }

    /**
     * Called once when the {@link MainMenuScreen} switches to this screen.
     *
     * <p>
     *     Loads textures, builds the board, creates the background batch,
     *     constructs a Scene2D exit button, and registers the input multiplexer.
     *     Also restarts background music.
     * </p>
     */
    @Override
    public void show() {
        if(!backgroundMusic.isPlaying()) backgroundMusic.play();

        loadTextures();
        buildMap();

        bgBatch = new SpriteBatch();
        exitButton();

        InputMultiplexer multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(uiStage);
        multiplexer.addProcessor(controller);
        Gdx.input.setInputProcessor(multiplexer);
    }

    /**
     * Render is executed each frame.
     *
     * <p>
     *     Clears the back buffer, draws the background, board, and all
     *     placed pieces ({@link #drawPieces()}). If {@code gameOver} is true, game over is
     *     drawn. Also shows possible move of user depending on which tile they hover over
     *     ({@link #onHover()})
     * </p>
     *
     * @param delta time in seconds since the last frame
     */
    @Override
    public void render(float delta) {
        //Clear the back buffer.
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        bgViewport.apply();

        bgBatch.setProjectionMatrix(bgCamera.combined);
        bgBatch.begin();
        // Fill the entire bgViewport with the background texture
        bgBatch.draw(background, 0, 0, bgViewport.getWorldWidth(), bgViewport.getWorldHeight());
        bgBatch.end();

        viewport.apply();
        renderer.setView(camera);
        renderer.render();

        game.batch.setProjectionMatrix(camera.combined);
        game.batch.begin();

        drawPieces();

        if(gameOver){
            game.batch.draw(gameOverPng,-10, 400);
        }

        onHover();

        game.batch.end();

        uiStage.act();
        uiStage.draw();
    }

    /**
     * Build board and centers it in the center of the screen
     */
    private void buildMap(){
        tiledMap = new TmxMapLoader().load("HexagonalGrid.tmx");
        renderer = new HexagonalTiledMapRenderer(tiledMap);
        TiledMapTileLayer layer = (TiledMapTileLayer) tiledMap.getLayers().get("Tile Layer 1");
        int mapWidthInTiles = layer.getWidth();
        int mapHeightInTiles = layer.getHeight();
        float tileWidth = layer.getTileWidth();   // from Tiled
        float tileHeight = layer.getTileHeight(); // from Tiled

        float mapPixelWidth = mapWidthInTiles * tileWidth * 0.75f + (tileWidth * 0.25f);
        float mapPixelHeight = mapHeightInTiles * tileHeight;

        camera.position.set(mapPixelWidth / 2f, mapPixelHeight / 2f, 0f);
        camera.update();
    }

    /** Load every texture used by this screen. */
    private void loadTextures() {
        warlock      = new Texture("warlock.png");
        monster      = new Texture("Goblin.png");
        warlockTurn  = new Texture("warlock_turn.png");
        monsterTurn  = new Texture("goblin_turn.png");
        background   = new Texture("bg.jpg");
        gameOverPng  = new Texture("gameover.png");
        exitTexture  = new Texture("Exit_Game.png");
    }


    /**
     * Make an exit button in the top right corner of the screen using Scene2D.
     *<p>
     *     Button resize when the user hover over it and will close game if
     *     clicked.
     *</p>
     *
     */
    private void exitButton(){

        uiStage = new Stage(new ScreenViewport());
        exitImage = new Image(exitTexture);
        exitImage.setScale(0.4f);
        exitImage.addListener(new InputListener() {
            private boolean hovering = false;

            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if(button == Input.Buttons.LEFT) {
                    Gdx.app.exit();
                }
                return true;
            }

            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                if(!hovering) {
                    hovering = true;
                    exitImage.setScale(0.42f);
                }
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                if(hovering) {
                    hovering = false;
                    exitImage.setScale(0.4f);
                }
            }
        });

        uiStage.addActor(exitImage);

    }

    /**
     * Draws all pieces that are placed into HashMap {@link Board#HexBoard} and draws players turn
     */
    private void drawPieces(){
        for(Map.Entry<HexCell, Piece> entry : Board.HexBoard.entrySet()) {
            HexCell cell = entry.getKey();
            int playerVal = Board.HexBoard.get(cell).val;
            Point center = layout.hexToPixel(cell);
            if(playerVal == 1){
                game.batch.draw(warlock, (float) center.x - ((float) (warlock.getWidth() + 15) / 2)  , (float) center.y - ((float) (warlock.getHeight() + 15) / 2), warlock.getWidth() + 15,warlock.getHeight() + 15);
            } else {
                game.batch.draw(monster, (float) center.x - ((float) (monster.getWidth() + 19) / 2) , (float) center.y - ((float) (monster.getHeight() + 19) / 2), monster.getWidth() + 19,monster.getHeight() + 19);
            }
        }
        if(Board.player.val == 1){
            game.batch.draw(warlockTurn,8,20,105,90);
        }else{
            game.batch.draw(warlock,10,20,100,75);
        }

        if(Board.player.val == 2){
            game.batch.draw(monsterTurn,492,20,110,90);
        }else{
            game.batch.draw(monster,500,20,100,80);
        }

    }

    /**
     * Displays a transparent image of who's turn it is in the hexagon
     */
    private void onHover(){ //

        Vector3 worldCoords = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

        Point p = new Point(worldCoords.x, worldCoords.y);
        FractionalHexCube frac = layout.pixelToHex(p);
        HexCell c = frac.hexRound();

        HexCell hoverCell = new HexCell(c.q, c.r, c.s);
        int newChainVal = board.legal(hoverCell, Board.player);


        Point center = layout.hexToPixel(hoverCell);
        if(newChainVal > 0) {


            game.batch.setColor(1f, 1f, 1f, 0.5f);
            if (Board.player.val == 1) {
                game.batch.draw(warlock, (float) center.x - ((float) (warlock.getWidth() + 15) / 2)  , (float) center.y - ((float) (warlock.getHeight() + 15) / 2), warlock.getWidth() + 15,warlock.getHeight() + 15);
            }
            if (Board.player.val == 2) {
                game.batch.draw(monster, (float) center.x - ((float) (monster.getWidth() + 19) / 2) , (float) center.y - ((float) (monster.getHeight() + 19) / 2), monster.getWidth() + 19,monster.getHeight() + 19);
            }

        }

        game.batch.setColor(1f, 1f, 1f, 1f); // Reset to normal

    }




    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        bgViewport.update(width, height);
        uiStage.getViewport().update(width, height, true);
        float buttonX = width - exitImage.getWidth() * exitImage.getScaleX() - 10;
        float buttonY = height - exitImage.getHeight() * exitImage.getScaleY() - 10;
        exitImage.setPosition(buttonX, buttonY);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    /**
     * Dispose of all textures, batch, board, and Scene23 exitButton made in this screen
     */
    @Override
    public void dispose() {
        bgBatch.dispose();

        warlock.dispose();
        monster.dispose();
        warlockTurn.dispose();
        monsterTurn.dispose();
        background.dispose();
        gameOverPng.dispose();
        exitTexture.dispose();

        tiledMap.dispose();
        renderer.dispose();

        uiStage.dispose();

    }
}
