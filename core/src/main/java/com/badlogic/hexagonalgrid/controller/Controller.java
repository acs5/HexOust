package com.badlogic.hexagonalgrid.controller;

import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.hexagonalgrid.model.Board;

public class Controller implements InputProcessor {

    private OrthographicCamera camera;
    private float hexWidth = 64;
    private float hexHeight = 55;
    private float gridWidth;
    private float gridHeight;

    public Controller( OrthographicCamera camera) {
        gridWidth = hexWidth * 0.75f;
        gridHeight = hexHeight;
        this.camera = camera;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0));
        float worldX = worldCoords.x;
        float worldY = worldCoords.y;

        // 2) Calculate tileX by dividing by (0.75 * tileWidth)
        float tileWidth = 64f;  // or read from TiledMapTileLayer
        float tileHeight = 55f; // or read from TiledMapTileLayer
        float horizSpacing = tileWidth * 0.75f; // 64 * 0.75 = 48

        int tileX = (int)(worldX / horizSpacing);

        // 3) For "Odd" staggering: odd columns shift down by half a tile
        // (Note: (tileX & 1) == 1 is a quick way of testing for odd columns)
        boolean isOddCol = ((tileX & 1) == 1);
        float yOffset = isOddCol ? (tileHeight / 2f) : 0f;

        // 4) Compute tileY (accounting for the offset)
        int tileY = (int)((worldY - yOffset) / tileHeight);

        System.out.println("Clicked hex tile at: (" + tileX + ", " + tileY + ")");
//        if(Board.)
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
