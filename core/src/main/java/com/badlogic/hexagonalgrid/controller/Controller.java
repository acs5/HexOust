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

public class Controller implements InputProcessor {

    private OrthographicCamera camera;
    private Layout layout;
    private Board board;
    Sound moveSound;

    public Controller(OrthographicCamera camera, Layout layout, HexOust game, GUI gui) {
        this.camera = camera;
        this.layout = layout;
        this.board = new Board(game, gui);
        moveSound = Gdx.audio.newSound(Gdx.files.internal("move_sound.mp3"));
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {

        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0));


        Point p = new Point(worldCoords.x, worldCoords.y);
        FractionalHexCube frac = layout.pixelToHex(p);
        HexCell c = frac.hexRound();


        HexCell clickedCell = new HexCell(c.q, c.r, c.s);
        System.out.println("Clicked: " + clickedCell.q + ", " + clickedCell.r + ", " + clickedCell.s);

        int newChainVal = board.legal(clickedCell, Board.player);

        if(newChainVal > 0) {
            board.moveAndCapture(clickedCell, Board.player.val, newChainVal);
            moveSound.play();
        }else{
            System.out.println("Cant place here");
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
