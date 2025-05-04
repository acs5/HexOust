package com.badlogic.hexagonalgrid.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.hexagonalgrid.HexOust;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.hexagonalgrid.model.Board;

/**
 * Main Menu screen giving user the option too:
 *
 * <ul>
 *     <li>Start a new Game</li>
 *     <li>Exit the Game</li>
 * </ul>
 */
public class MainMenuScreen implements Screen {

    private HexOust game;
    private Texture background;
    private Texture new_game;
    private Texture exit_game;

    public static Music backgroundMusic;

    private OrthographicCamera camera;
    private FitViewport viewport;
    public MainMenuScreen(HexOust game) {
        this.game = game;
        new_game = new Texture("New_Game.png");
        exit_game = new Texture("Exit_Game.png");
        background = new Texture("menuBG.png");

        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("ghost_soundtrack.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.2f);
    }

    @Override
    public void show() {
        if(!backgroundMusic.isPlaying()) backgroundMusic.play();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);



        float screenWidth = Gdx.graphics.getWidth();
        float screenHeight = Gdx.graphics.getHeight();

        float buttonWidth = new_game.getWidth() - 50;
        float buttonHeight = new_game.getHeight() - 50;

        float x = (screenWidth - buttonWidth) / 2;
        float y = (screenHeight - buttonHeight) / 2 - 180;
        float y2 = (screenHeight - buttonHeight) / 4 - 100;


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
        backgroundMusic.dispose();
    }
}
