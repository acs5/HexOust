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

/**
 * Main logic engine.
 *
 * <ul>
 *   <li>Stores all information on game state as cached data in the the hashmap.</li>
 *   <li>Runs checks on legalities of moves and boardstates.</li>
 * </ul>
 */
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


    /**
     * Returns the chainlength of the given starting cell and player
     *
     * <p>
     * Called by {@link #legal}.
     * Uses a breath first search to itterate over the chain of cells starting from the current location.
     * </p>
     * @param start Cell the cell to start the chain from
     * @param opPlayer The active player whose cells are being searched
     * @return Returns the chain length.
     */
    public int chainLength(HexCell start, int opPlayer) {
        //hashset of searched cells
        HashSet<HexCell> SearchedCells = new HashSet<>();
        //hashset of cells to search
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        //count to store the value of the chainlength
        int count = 0;
        //adds the starting cell to the to search list
        ToSearchCells.add(start);
        //as long as there are cells to search pull the next cell from the list of cells to search and add all neighboring cells that havent been searched and are controlled by
        //the current player to the to search list, then remove the searched cell from the list and increment the chainlength count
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
        //returns the value of the chainlength
        return count;
    }

    /**
     * Returns the highest chainlength out of all adjacent opposing cells
     *
     * <p>
     * Called by {@link #legal}.
     * Uses a breath first search to itterate over the chain of cells starting from the current location.
     * When an adjacent opposing cell is found, the chain length to return is updated to be the highest chain length found.
     * </p>
     * @param start Cell the cell to start the chain from
     * @param opPlayer The active player whose cells are being searched
     * @return returns the highest chain length of the opposing player.
     */
    public int highestOppChain(HexCell start, int opPlayer) {
        //hashset of searched cells
        HashSet<HexCell> SearchedCells = new HashSet<>();
        //hashset of cells to search
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        //count to store the value of the highest opposing chainlength
        int count = 0;
        //temp count to compare the 2 chainlengths and find the greatest one
        int temp = 0;
        //opposing players value
        int oppPlayer;
        if (opPlayer == 1) {
            oppPlayer = 2;
        } else {
            oppPlayer = 1;
        }
        //start the itteration at the given starting cell
        ToSearchCells.add(start);
        //as long as there are cells to search pull the next cell from the list of cells to search and add all neighboring cells that havent been searched and are controlled by
        //the current player to the to search list, then remove the searched cell from the list
        //all cells found of the opposing player have their chainlength checked and the highest chainlength found is returned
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

    /**
     * Walks the given chain and removes the adjacent opposing ells from the board
     * <p>
     * Called by {@link #moveAndCapture}.
     * Uses a breath first search to itterate over the chain of cells starting from the current location.
     * Removes each cell from {@code HexBoard} after it has been visited.
     * </p>
     * @param start Cell the cell to start the chain from
     * @param opPlayer The active player whose cells are being searched
     */
    public void walkRemove (HexCell start, int opPlayer) {
        //hashset of searched cells
        HashSet<HexCell> SearchedCells = new HashSet<>();
        //hashset of cells to search
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        //start the itteration at the given starting cell
        ToSearchCells.add(start);
        System.out.println("Player " + opPlayer + " chain of length " + HexBoard.get(start).chain + " removed");
        //as long as there are cells to search pull the next cell from the list of cells to search and add all neighboring cells that havent been searched and are controlled by
        //the current player to the to search list, then remove the searched cell from the list and from the hexboard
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

    /**
     * Makes a move and check if game over
     *
     * <p>
     * Uses a breath first search to itterate over the chain of cells starting from the current location.
     * When a cell is visited its chain length is updated to store the new chainlength resulting from the move.
     * When an opposing cells is seen {@link #walkRemove} is called to remove the chain of the opposing player as a result of the move.
     * If the move is a capturing move and as a result the opposing player has no more pieces left stored in {@code HexBoard} the game is over.
     * </p>
     * @param start Cell the cell to start the chain from
     * @param opPlayer The active player whose cells are being searched
     * @param newChainLength the new chainLength to store in the visited cells
     */
    public void moveAndCapture (HexCell start, int opPlayer, int newChainLength) {
        //hashset of searched cells
        HashSet<HexCell> SearchedCells = new HashSet<>();
        //hashset of cells to search
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        //generate a piece to add to the board at the location of the move
        Piece startingPiece = new Piece(opPlayer, newChainLength);
        HexBoard.put(start, startingPiece);
        //boolean used to check if the game has ended
        boolean gameOver = true;
        //boolean used to check if a move is a capturing move
        boolean capturingMove = false;
        //integer storing the value of the opposing player
        int oppPlayer;
        if (opPlayer == 1) {
            oppPlayer = 2;
        } else {
            oppPlayer = 1;
        }
        //start the itteration at the given starting cell
        ToSearchCells.add(start);
        //as long as there are cells to search pull the next cell from the list of cells to search and add all neighboring cells that havent been searched and are controlled by
        //the current player to the to search list, then remove the searched cell from the list and from the hexboard, replacing them on the hexboard with a piece that has the updated chainlength
        //if an opposing piece is seen during the itteration the move is a capturing move and walkRemove is called on the opposing piece to remove its chain from the board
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

        //if the move is a capturing move play sound effects and check to see if the game is over
        if (capturingMove) {

            goblinSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("goblin_sound.mp3"));
            humanSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("human_sound.mp3"));

            //itterate over the board to see if the opposing player has pieces on the board
            for (Piece piece : HexBoard.values()) {
                if (piece.val == oppPlayer) {
                    System.out.println("Found a piece with value " + oppPlayer + "game is not over.");
                    gameOver = false;
                    break;
                }
            }

            //
            if (gameOver) {
                gameOverSound = Gdx.audio.newSound(com.badlogic.gdx.Gdx.files.internal("game_over.mp3"));
                System.out.println("Game is over, player " + opPlayer + " has won!");
                Gdx.input.setInputProcessor(null);
                MainMenuScreen.backgroundMusic.dispose();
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

        //if the move is not a capturing move, change the player whose turn it is
        if (!capturingMove) {
            switchPlayer();
        }
    }

    /**
     * Verify functionality of certain methods.
     * <p>
     * check if a cell is occupied, returns the player object of who controls the cell if occupied otherwise returns null if empty. Only used in {@link tests.BoardTest}
     * </p>
     * @param cell the cell to check
     * @return the player  of who controls the cell
     */
    public int occupied(HexCell cell) {
        return HexBoard.get(cell).val;
    }


    /**
     * Called by {@link #moveAndCapture} to swap the current player.
     * <p>
     * changes the value of player from 1 to 2 or 2 to 1
     * </p>
     */
    public static void switchPlayer() {
        player.val = (player.val == 1) ? 2 : 1;
        System.out.println("This is now player " + player.val);
    }

    /**
     * Returns the value of the Hexcell a after adding the Hexcell b
     * <p>
     * Called by {@link #chainLength} {@link #highestOppChain} {@link #moveAndCapture} {@link #walkRemove} to find adjacent occupied cells.
     * </p>
     * @param a the hexcell being added to
     * @param b the hexcell to add
     *
     * @return returns an added {@link HexCell}
     */
    public HexCell add(HexCell a, HexCell b) {
        return new HexCell(a.q + b.q, a.r + b.r, a.s + b.s);
    }

    /**
     * Returns the value of the hexcell a after subtracting the hexcell b
     * <p>
     * Called by {@link #chainLength} {@link #highestOppChain} {@link #moveAndCapture} {@link #walkRemove} to find adjacent occupied cells.
     * </p>
     * @param a the hexcell being subtracted from
     * @param b the hexcell to subtract
     * @return returns a subtracted {@link HexCell}
     */
    public HexCell subtract(HexCell a, HexCell b)
    {
        return new HexCell(a.q - b.q, a.r - b.r, a.s - b.s);
    }

    /**
     * Returns an integer of 0 if the move is illegal, if the move is legal returns the length of the chain that the move would create.
     * <p>
     * Called by {@link com.badlogic.hexagonalgrid.controller.Controller} {@link com.badlogic.hexagonalgrid.controller.Controller#touchDown} to verify legality of a move.
     * Checks to see if the cell is occupied or outside of the board as that is the most simple way to see an illegal move.
     * Calls {@link #chainLength} to find the length of the chain the move would create, if it is 1 then the move is legal,
     * If the chain is greater than 1 the highest opposing chain is then checked and if it is less than the chain length and greater than 0 the move is legal.
     * </p>
     *
     * @param cell cell to check
     * @param player current player
     *
     * @return returns an integer of 0 if the move is illegal, if the move is legal returns the length of the chain that the move would create.
     */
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
        newChainLength = chainLength(cell, player.val);
        if (newChainLength == 1) {
//            System.out.println("Cell is free to occupy.");
            return newChainLength;
        } else {
            if (highestOppChain(cell, player.val) < newChainLength && highestOppChain(cell, player.val) != 0) {

                return newChainLength;
            } else {
                return 0;
            }
        }
    }
}
