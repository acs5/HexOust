package com.badlogic.hexagonalgrid.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.hexagonalgrid.HexagonalGrid;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.hexagonalgrid.model.Board;


public class MainMenuScreen implements Screen {

    private HexagonalGrid game;
    private Texture background;
    private Texture new_game;
    private Texture exit_game;

    private OrthographicCamera camera;
    private FitViewport viewport;
    public MainMenuScreen(HexagonalGrid game) {
        this.game = game;
        new_game = new Texture("New_Game.png");
        exit_game = new Texture("Exit_Game.png");
        background = new Texture("menuBG.png");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float v) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);



        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        float buttonWidth = new_game.getWidth() - 50;
        float buttonHeight = new_game.getHeight() - 50;

        float x = (screenWidth - buttonWidth) / 2;  // Center X
        float y = (screenHeight - buttonHeight) / 2 - 180; // Center Y
        float y2 = (screenHeight - buttonHeight) / 4 - 100; // Center Y


        game.batch.begin();
        game.batch.draw(background, 0, 0, screenWidth, screenHeight);
        if(Gdx.input.getX() < x + buttonWidth && Gdx.input.getX() > x && screenHeight - Gdx.input.getY() < y + buttonHeight && screenHeight - Gdx.input.getY() > y) {
            game.batch.draw(new_game, x-5, y, buttonWidth+10, buttonHeight+10);
            if(Gdx.input.justTouched()) {
                this.dispose();
                Board.switchPlayer();
                game.setScreen(new GUI(game));
            }
        }else{
            game.batch.draw(new_game, x, y,buttonWidth,buttonHeight);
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
    public void resize(int width, int height) {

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
        new_game.dispose();
        exit_game.dispose();
    }
}
