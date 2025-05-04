package com.badlogic.hexagonalgrid.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.hexagonalgrid.FractionalHexCube;
import com.badlogic.hexagonalgrid.HexOust;
import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.Point;
import com.badlogic.hexagonalgrid.model.Board;
import com.badlogic.hexagonalgrid.model.HexCell;
import com.badlogic.hexagonalgrid.view.GUI;

/**
 * Input controller for HexOust.
 *
 * <p>
 *     Converts screen clicks into board coordinates, checks if the move is
 *     legal, triggers the capture logic on the {@link Board} model, and plays
 *     a feedback sound
 * </p>
 */

public class Controller implements InputProcessor {

    /** Camera used to project between screen and world coordinates. */
    private OrthographicCamera camera;
    private Layout layout;
    private Board board;

    /** Sound effect played after each move. */
    private final Sound moveSound;

    /**
     * Creates a new controller instance.
     *
     * @param camera orthographic camera used to get coordinates
     * @param layout hex‑grid layout helper
     * @param game reference to the main game class (needed by {@link Board})
     * @param gui GUI helper (needed for {@link Board})
     */
    public Controller(OrthographicCamera camera, Layout layout, HexOust game, GUI gui) {
        this.camera = camera;
        this.layout = layout;
        this.board = new Board(game, gui);
        moveSound = Gdx.audio.newSound(Gdx.files.internal("move_sound.mp3")); //player move sound effect
    }

    /**
     * Called by LibGDX when the user clicks the screen.
     *
     * <ol>
     *     <li>Unprojects the click from screen‑space (pixels) to world‑space.</li>
     *     <li>Converts the world coordinate to a fractional hex.</li>
     *     <li>Rounds to the nearest integer cube coordinate.</li>
     *     <li>Asks the {@link Board} if the move is legal and, if so, executes it.</li>
     *     <li>Plays a feedback sound so the player knows the click was accepted.</li>
     * </ol>
     */
    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {


        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0)); // converts screen space to world coordinates

        Point p = new Point(worldCoords.x, worldCoords.y); //stores x and y so can be used to get hex coordinates
        FractionalHexCube frac = layout.pixelToHex(p); // converts the pixels to hex values q r s
        HexCell cell = frac.hexRound(); // rounds them to nearest ints

        int newChainVal = board.legal(cell, Board.player); //validate move

        if(newChainVal > 0) { // if legal move
            board.moveAndCapture(cell, Board.player.val, newChainVal); //go to board logic to see if capturing
            moveSound.play(); // play sound
        }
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
