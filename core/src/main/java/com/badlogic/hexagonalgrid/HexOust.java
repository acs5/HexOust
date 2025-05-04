package com.badlogic.hexagonalgrid;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.hexagonalgrid.view.MainMenuScreen;


/** Main class were game starts and goes to {@link MainMenuScreen}*/
public class HexOust extends Game {
    /** Shared sprite batch so screens draw with the same instance. */
    public SpriteBatch batch;

    /** Called once at app start‑up. */
    @Override
    public void create() {
        batch = new SpriteBatch();
        this.setScreen(new MainMenuScreen(this));
    }

    @Override
    public void render() {
        super.render();
    }

    /** Free resources when the application exits. */
    @Override
    public void dispose() {
        batch.dispose();
    }

}
