package com.badlogic.hexagonalgrid.view;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.hexagonalgrid.HexagonalGrid;
import com.badlogic.hexagonalgrid.model.Board;

public class GameOverScreen implements Screen {
    private Texture background;
    private Texture mainMenu;
    private Texture exit_game;
    private HexagonalGrid game;
    private final OrthographicCamera cam;
    private final Viewport viewport;

    public GameOverScreen(HexagonalGrid game, int player) {
        this.game = game;
        cam = new OrthographicCamera();
        viewport = new FitViewport(1366, 800, cam);
        cam.position.set(1366/2f, 800/2f, 0);
        cam.update();

        if (player == 1) {
            mainMenu = new Texture("human_menuButton.png");
            exit_game = new Texture("human_exitButton.png");
            background = new Texture("humanBG.jpg");
        }else{
            mainMenu = new Texture("monster_mainButton.png");
            exit_game = new Texture("monster_exitButton.png");
            background = new Texture("monsterBG.jpg");
        }

    }
    @Override
    public void show() {

    }

    @Override
    public void render(float v) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        game.batch.setProjectionMatrix(cam.combined);

        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        float buttonWidth = mainMenu.getWidth() - 50;
        float buttonHeight = mainMenu.getHeight() - 50;

        float x = (screenWidth - buttonWidth) / 2;  // Center X
        float y = (screenHeight - buttonHeight) / 2 - 150; // Center Y
        float y2 = (screenHeight - buttonHeight) / 4 - 100; // Center Y


        game.batch.begin();
        game.batch.draw(background, 0, 0, screenWidth, screenHeight);
        if(Gdx.input.getX() < x + buttonWidth && Gdx.input.getX() > x && screenHeight - Gdx.input.getY() < y + buttonHeight && screenHeight - Gdx.input.getY() > y) {
            game.batch.draw(mainMenu, x-5, y, buttonWidth+10, buttonHeight+10);
            if(Gdx.input.justTouched()) {
                this.dispose();
                game.setScreen(new MainMenuScreen(game));
            }
        }else{
            game.batch.draw(mainMenu, x, y,buttonWidth,buttonHeight);
        }

        if(Gdx.input.getX() < x + buttonWidth && Gdx.input.getX() > x && screenHeight - Gdx.input.getY() < y2 + buttonHeight && screenHeight - Gdx.input.getY() > y2) {
            game.batch.draw(exit_game, x-5, y2, buttonWidth+10, buttonHeight+10);
            if (Gdx.input.justTouched()){
                Gdx.app.exit();
            }
        }else{
            game.batch.draw(exit_game, x, y2,buttonWidth,buttonHeight);
        }

        game.batch.end();
    }

    @Override
    public void resize(int i, int i1) {
        viewport.update(i, i1, true);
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
