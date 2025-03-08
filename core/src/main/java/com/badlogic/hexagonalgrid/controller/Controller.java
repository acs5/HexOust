package com.badlogic.hexagonalgrid.controller;

import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.hexagonalgrid.model.Board;

public class Controller implements InputProcessor {

    private OrthographicCamera camera;
    private float hexWidth = 64;
    private float hexHeight = 55;

    public Controller( OrthographicCamera camera) {
        this.camera = camera;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // Convert screen coordinates to world coordinates
        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0));

        // Calculate approximate column and row
        float col = worldCoords.x / (hexWidth * 0.75f);
        float row = worldCoords.y / hexHeight;

        // Convert to integer tile indices
        int tileX = (int) col;
        int tileY = (int) row;

        // Adjust for staggered columns (flat-top hex grids stagger in Y direction)
        if (tileX % 2 == 1) {
            tileY = (int) ((worldCoords.y - (hexHeight / 2)) / hexHeight);
        }

        System.out.println("Clicked hex tile at: (" + tileX + ", " + tileY + ")");

        Board.switchPlayer();
        return true;
    }

    @Override public boolean keyDown(int keycode) { return false; }
    @Override public boolean keyUp(int keycode) { return false; }
    @Override public boolean keyTyped(char character) { return false; }
    @Override public boolean touchUp(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean touchDragged(int screenX, int screenY, int pointer) { return false; }
    @Override public boolean touchCancelled(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean mouseMoved(int screenX, int screenY) { return false; }
    @Override public boolean scrolled(float amountX, float amountY) { return false; }
}
