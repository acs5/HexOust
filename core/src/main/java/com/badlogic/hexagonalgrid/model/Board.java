package com.badlogic.hexagonalgrid.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.hexagonalgrid.HexOust;
import com.badlogic.hexagonalgrid.view.GUI;
import com.badlogic.hexagonalgrid.view.GameOverScreen;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.hexagonalgrid.view.MainMenuScreen;

public class Board {
    //hashmap to store the state of each cell with the cell coordinates as the key and the player type as the value
    public static HashMap<HexCell, Piece> HexBoard;
    public static Player player;
    public static Piece piece;
    static public ArrayList<HexCell> directions = new ArrayList<HexCell>(){{add(new HexCell(1, 0, -1)); add(new HexCell(1, -1, 0)); add(new HexCell(0, -1, 1));;}};
    Sound goblinSound;
    Sound humanSound;
    Sound gameOverSound;
    private HexOust game;
    private GUI gui;

    //constructor for board
    public Board(HexOust game, GUI gui) {
        this.game = game;
        this.gui = gui;
        this.HexBoard = new HashMap<>();
        this.player = new Player(1);
    }



    public int chainLength(HexCell start, int opPlayer) {
        HashSet<HexCell> SearchedCells = new HashSet<>();
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        int count = 0;
        ToSearchCells.add(start);
        while (!ToSearchCells.isEmpty()) {
            HexCell opCell = ToSearchCells.iterator().next();
            for (HexCell direction : directions) {
                HexCell neighborAdd = add(opCell, direction);
                HexCell neighborSubtract = subtract(opCell, direction);
                if (!ToSearchCells.contains(neighborAdd) && !SearchedCells.contains(neighborAdd) && HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == opPlayer) {
                    ToSearchCells.add(neighborAdd);
                }
                if (!ToSearchCells.contains(neighborSubtract) && !SearchedCells.contains(neighborSubtract) && HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == opPlayer) {
                    ToSearchCells.add(neighborSubtract);
                }
            }
            SearchedCells.add(opCell);
            ToSearchCells.remove(opCell);
            count++;
        }
        return count;
    }

    public int highestOppChain(HexCell start, int opPlayer) {
        HashSet<HexCell> SearchedCells = new HashSet<>();
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        int count = 0;
        int temp = 0;
        int oppPlayer;
        if (opPlayer == 1) {
            oppPlayer = 2;
        } else {
            oppPlayer = 1;
        }
        ToSearchCells.add(start);
        while (!ToSearchCells.isEmpty()) {
            HexCell opCell = ToSearchCells.iterator().next();
            for (HexCell direction : directions) {
                HexCell neighborAdd = add(opCell, direction);
                HexCell neighborSubtract = subtract(opCell, direction);
                if (!ToSearchCells.contains(neighborAdd) && !SearchedCells.contains(neighborAdd) && HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == opPlayer) {
                    ToSearchCells.add(neighborAdd);
                }
                if (!ToSearchCells.contains(neighborSubtract) && !SearchedCells.contains(neighborSubtract) && HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == opPlayer) {
                    ToSearchCells.add(neighborSubtract);
                }
                if (HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == oppPlayer) {
                    temp = HexBoard.get(neighborAdd).chain;
                    if (temp > count) {
                        count = temp;
                    }
                }
                if (HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == oppPlayer) {
                    temp = HexBoard.get(neighborSubtract).chain;
                    if (temp > count) {
                        count = temp;
                    }
                }
            }
            SearchedCells.add(opCell);
            ToSearchCells.remove(opCell);
        }
        return count;
    }

    public void walkRemove (HexCell start, int opPlayer) {
        HashSet<HexCell> SearchedCells = new HashSet<>();
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        ToSearchCells.add(start);
        System.out.println("Player " + opPlayer + " chain of length " + HexBoard.get(start).chain + " removed");
        while (!ToSearchCells.isEmpty()) {
            HexCell opCell = ToSearchCells.iterator().next();
            for (HexCell direction : directions) {
                HexCell neighborAdd = add(opCell, direction);
                HexCell neighborSubtract = subtract(opCell, direction);
                if (!ToSearchCells.contains(neighborAdd) && !SearchedCells.contains(neighborAdd) && HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == opPlayer) {
                    ToSearchCells.add(neighborAdd);
                }
                if (!ToSearchCells.contains(neighborSubtract) && !SearchedCells.contains(neighborSubtract) && HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == opPlayer) {
                    ToSearchCells.add(neighborSubtract);
                }
            }
            SearchedCells.add(opCell);
            ToSearchCells.remove(opCell);
            HexBoard.remove(opCell);
        }
    }

    public void moveAndCapture (HexCell start, int opPlayer, int newChainLength) {
        HashSet<HexCell> SearchedCells = new HashSet<>();
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        Piece startingPiece = new Piece(opPlayer, newChainLength);
        HexBoard.put(start, startingPiece);
        boolean gameOver = true;
        boolean capturingMove = false;
        int oppPlayer;
        if (opPlayer == 1) {
            oppPlayer = 2;
        } else {
            oppPlayer = 1;
        }
        ToSearchCells.add(start);
        while (!ToSearchCells.isEmpty()) {
            HexCell opCell = ToSearchCells.iterator().next();
            Piece replacement = new Piece (opPlayer, newChainLength);
            for (HexCell direction : directions) {
                HexCell neighborAdd = add(opCell, direction);
                HexCell neighborSubtract = subtract(opCell, direction);
                if (!ToSearchCells.contains(neighborAdd) && !SearchedCells.contains(neighborAdd) && HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == opPlayer) {
                    ToSearchCells.add(neighborAdd);
                }
                if (!ToSearchCells.contains(neighborSubtract) && !SearchedCells.contains(neighborSubtract) && HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == opPlayer) {
                    ToSearchCells.add(neighborSubtract);
                }
                if (HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == oppPlayer && HexBoard.get(neighborAdd).chain < newChainLength) {
                    System.out.println("Removing player " + oppPlayer + " chain");
                    capturingMove = true;
                    walkRemove(neighborAdd, oppPlayer);
                }
                if (HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == oppPlayer && HexBoard.get(neighborSubtract).chain < newChainLength) {
                    System.out.println("Removing player " + oppPlayer + " chain");
                    capturingMove = true;
                    walkRemove(neighborSubtract, oppPlayer);
                }
            }
            SearchedCells.add(opCell);
            ToSearchCells.remove(opCell);
            HexBoard.replace(opCell, replacement);
        }
        if (capturingMove) {

            goblinSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("goblin_sound.mp3"));
            humanSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("human_sound.mp3"));

            for (Piece piece : HexBoard.values()) {
                if (piece.val == oppPlayer) {
                    System.out.println("Found a piece with value " + oppPlayer + "game is not over.");
                    gameOver = false;
                    break;
                }
            }
            if (gameOver) {
                gameOverSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("game_over.mp3"));
                System.out.println("Game is over, player " + opPlayer + " has won!");
                Gdx.input.setInputProcessor(null);
                MainMenuScreen.backgroundMusic.stop();
                gui.setGameOver(true);
                gameOverSound.play(0.2f);
                Timer.schedule(new Timer.Task() {
                    @Override
                    public void run () {
                        game.setScreen(new GameOverScreen(game, opPlayer));
                    }
                }, 4f);
                return;
            }
            if(player.val == 2){
                humanSound.play();
            }else{
                goblinSound.play();
            }
        }
        if (!capturingMove) {
            switchPlayer();
        }
    }

    //check if a cell is occupied, returns the player object of who controlls the cell if occupied otherwise returns null if empty
    public int occupied(HexCell cell) {
        return HexBoard.get(cell).val;
    }

    // changes player
    public static void switchPlayer() {
        player.val = (player.val == 1) ? 2 : 1;
        System.out.println("This is now player " + player.val);
    }

    /*
    public void move(HexCell cell, int chain) {
        Piece p = new Piece (player.val, chain);
        this.HexBoard.put(cell, p);
        System.out.println("player " + HexBoard.get(cell).val + " added at location");
        System.out.println("player " + HexBoard.get(cell).val + " contains a chain of " + chainLength(cell, HexBoard.get(cell).val));
        switchPlayer();
    }
    */

    public HexCell add(HexCell a, HexCell b) {
        return new HexCell(a.q + b.q, a.r + b.r, a.s + b.s);
    }

    public HexCell subtract(HexCell a, HexCell b)
    {
        return new HexCell(a.q - b.q, a.r - b.r, a.s - b.s);
    }

    public int legal(HexCell cell, Player player) {

        int newChainLength;

        if (HexBoard.containsKey(cell)) {
//            System.out.println("Cell occupied by player " + HexBoard.get(cell));
            return 0;
        }

        if (Math.abs(cell.q) + Math.abs(cell.r) + Math.abs(cell.s) > 12){
//            System.out.println("Outside Board");
            return 0;
        }
        /*for (HexCell direction : directions) {
            HexCell neighborAdd = add(cell, direction);
            HexCell neighborSubtract = subtract(cell, direction);

            if (HexBoard.containsKey(neighborAdd)) {
                int neighborPlayerVal = HexBoard.get(neighborAdd).val;
                if (neighborPlayerVal == player.val) {
                    System.out.println("Adjacent cell " + neighborAdd + " occupied by your own piece, it has a chain length of " + HexBoard.get(neighborAdd).chain);
                    return false;
                }
            }

            // Check neighborSubtract
            if (HexBoard.containsKey(neighborSubtract)) {
                int neighborPlayerVal = HexBoard.get(neighborSubtract).val;
                if (neighborPlayerVal == player.val) {
                    System.out.println("Adjacent cell " + neighborAdd + " occupied by your own piece, it has a chain length of " + HexBoard.get(neighborSubtract).chain);
                    return false;
                }
            }

        }*/
        newChainLength = chainLength(cell, player.val);
        if (newChainLength == 1) {
//            System.out.println("Cell is free to occupy.");
            return newChainLength;
        } else {
            if (highestOppChain(cell, player.val) < newChainLength && highestOppChain(cell, player.val) != 0) {
                System.out.println("Cell is free to occupy, capturing move");
                return newChainLength;
            } else {
                return 0;
            }
        }
    }




}

//old logic for board using arraylists, swapped to hashmaps to reduce runtime
/*
   //check if arraylist contains the object meaning its occupied O(n) runtime will make faster
    public int occupied(int q, int r, int s) {
        if (HexBoard.contains(new HexCell (q, r, s, 1))) {
            return 1;
        } else {
            if (HexBoard.contains(new HexCell (q, r, s, 2))) {
                return 2;
            } else {
                return 0;
            }
        }
    }

    //if hex unoccupied generate new hex and add to array list
    public void Move(int q, int r, int s, int p) {
        if (this.occupied(q, r, s) != 0) {
            HexBoard.add(new HexCell(q, r, s, p));
        }
    }*/
/*
import java.util.ArrayList;

public class Board {
    //array list of functioning hex's
    public static ArrayList<HexCell> HexBoard = new ArrayList<HexCell>();

    public Board() {
        this.HexBoard = new ArrayList<HexCell>();
    }

   //check if arraylist contains the object meaning its occupied O(n) runtime will make faster
    public int occupied(int q, int r, int s) {
        if (HexBoard.contains(new HexCell (q, r, s, 1))) {
            return 1;
        } else {
            if (HexBoard.contains(new HexCell (q, r, s, 2))) {
                return 2;
            } else {
                return 0;
            }
        }
    }

    //if hex unoccupied generate new hex and add to array list
    public void Move(int q, int r, int s, int p) {
        if (this.occupied(q, r, s) != 0) {
            HexBoard.add(new HexCell(q, r, s, p));
        }
    }
*/
