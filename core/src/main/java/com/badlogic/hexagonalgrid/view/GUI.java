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


public class GUI implements Screen {

    private HexOust game;
    private Controller controller;
    private Layout layout;
    private Board board;

    private TiledMap tiledMap;
    private HexagonalTiledMapRenderer renderer;
    private OrthographicCamera camera;

    private Texture warlock;
    private Texture monster;
    private Texture warlockTurn;
    private Texture monsterTurn;
    private Texture background;
    private Texture gameOverPng;
    private FitViewport viewport;
    private Texture redx;


    private float mapPixelWidth;
    private float mapPixelHeight;

    private OrthographicCamera bgCamera;
    private FitViewport bgViewport;
    private SpriteBatch bgBatch;

    private Stage uiStage;
    private Texture exitTexture;
    private Image exitImage;
    public boolean gameOver = false;

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public GUI( HexOust game) {
        this.board = new Board(game, this);

        this.game = game;
        float display_x = Gdx.graphics.getWidth();
        float display_y = Gdx.graphics.getHeight();


        bgCamera = new OrthographicCamera();
        bgViewport = new FitViewport(display_x, display_y, bgCamera);
        bgCamera.setToOrtho(false,display_x, display_y);
        bgCamera.update();


        camera = new OrthographicCamera();
        viewport = new FitViewport(display_x,display_y, camera);
        camera.setToOrtho(false, display_x, display_y );



        tiledMap = new TmxMapLoader().load("HexagonalGrid.tmx");

        renderer = new HexagonalTiledMapRenderer(tiledMap);

        TiledMapTileLayer layer = (TiledMapTileLayer) tiledMap.getLayers().get("Tile Layer 1");
        for (int x = 0; x < layer.getWidth(); x++) {
            for (int y = 0; y < layer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = layer.getCell(x, y);

                if (cell == null || cell.getTile() == null) {
                    System.out.println("Tile at (" + x + ", " + y + ") is EMPTY");
                } else {
                    int tileID = cell.getTile().getId();
                    System.out.println("Tile at (" + x + ", " + y + ") has TileID: " + tileID);
                }
            }
        }
        int mapWidthInTiles = layer.getWidth();
        int mapHeightInTiles = layer.getHeight();

        float tileWidth = layer.getTileWidth();   // from Tiled
        float tileHeight = layer.getTileHeight(); // from Tiled

        layout = new Layout(
            Layout.flat,
            new Point(30.5, 32),
            new Point(305,385)
        );


        mapPixelWidth = mapWidthInTiles * tileWidth * 0.75f + (tileWidth * 0.25f);
        mapPixelHeight = mapHeightInTiles * tileHeight;


        camera.position.set(mapPixelWidth / 2f, mapPixelHeight / 2f, 0f);
        camera.update();

        bgBatch = new SpriteBatch();
        warlock = new Texture("warlock.png");
        monster = new Texture("Goblin.png");
        warlockTurn = new Texture("warlock_turn.png");
        monsterTurn = new Texture("goblin_turn.png");
        background = new Texture("bg.jpg");
        redx = new Texture("red_x.png");
        gameOverPng = new Texture("gameover.png");

        this.controller = new Controller(camera, layout, game, this);

    }

    @Override
    public void show() {
        if(!backgroundMusic.isPlaying()) backgroundMusic.play();
        uiStage = new Stage(new ScreenViewport());
        exitTexture = new Texture(Gdx.files.internal("Exit_Game.png"));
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
        InputMultiplexer multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(uiStage);
        multiplexer.addProcessor(controller);
        Gdx.input.setInputProcessor(multiplexer);
    }

    @Override
    public void render(float v) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        bgViewport.apply();
        bgCamera.update();
        bgBatch.setProjectionMatrix(bgCamera.combined);
        bgBatch.begin();
        // Fill the entire bgViewport with the background texture
        bgBatch.draw(background, 0, 0, bgViewport.getWorldWidth(), bgViewport.getWorldHeight());
        bgBatch.end();

        uiStage.act();
        uiStage.draw();

        viewport.apply();
        // Update the camera
        camera.update();

        // Render the map
        renderer.setView(camera);
        renderer.render();

        game.batch.setProjectionMatrix(camera.combined);
        game.batch.begin();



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

        if(gameOver){
            game.batch.draw(gameOverPng,-10, 400);
        }
        onHover();

        game.batch.end();
    }



    public void onHover(){ // displays a transparent image of whos turn it is in the hexagon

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
//        else { // display an X for invalid place
////            game.batch.setColor(1f, 1f, 1f, 0.5f); // Semi-transparent red X
//            game.batch.draw(redx, (float) center.x - ((float) (redx.getWidth()) / 2), (float) center.y - ((float) (redx.getHeight()) / 2) , redx.getWidth(), redx.getHeight());
//        }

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

    @Override
    public void dispose() {

    }
}
