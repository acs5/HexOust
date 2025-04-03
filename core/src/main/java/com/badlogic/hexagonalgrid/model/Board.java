package com.badlogic.hexagonalgrid.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Board {
    //hashmap to store the state of each cell with the cell coordinates as the key and the player type as the value
    public static HashMap<HexCell, Piece> HexBoard;
    public static Player player;
    public static Piece piece;
    static public ArrayList<HexCell> directions = new ArrayList<HexCell>(){{add(new HexCell(1, 0, -1)); add(new HexCell(1, -1, 0)); add(new HexCell(0, -1, 1));;}};



    public static int getPlayer(HexCell hex){
        return HexBoard.get(hex).val;
    }

    //constructor for board
    public Board() {
        this.HexBoard = new HashMap<>();
        this.player = new Player(1);
    }

    public int walkChain(HexCell start) {
        HashSet<HexCell> SearchedCells = new HashSet<>();
        HashSet<HexCell> ToSearchCells = new HashSet<>();
        int count = 0;
        int oppPlayer = HexBoard.get(start).val;
        ToSearchCells.add(start);
        while (!ToSearchCells.isEmpty()) {
            HexCell oppCell = ToSearchCells.iterator().next();
            for (HexCell direction : directions) {
                HexCell neighborAdd = add(oppCell, direction);
                HexCell neighborSubtract = subtract(oppCell, direction);
                if (!ToSearchCells.contains(neighborAdd) && !SearchedCells.contains(neighborAdd) && HexBoard.get(neighborAdd)!= null && HexBoard.get(neighborAdd).val == oppPlayer) {
                    ToSearchCells.add(neighborAdd);
                }
                if (!ToSearchCells.contains(neighborSubtract) && !SearchedCells.contains(neighborSubtract) && HexBoard.get(neighborSubtract)!= null && HexBoard.get(neighborSubtract).val == oppPlayer) {
                    ToSearchCells.add(neighborSubtract);
                }
            }
            SearchedCells.add(oppCell);
            ToSearchCells.remove(oppCell);
            count++;
        }
        return count;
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

    public void move(HexCell cell, int chain) {
        Piece p = new Piece (player.val, chain); 
        this.HexBoard.put(cell, p);
        System.out.println("player " + HexBoard.get(cell).val + " added at location");
        System.out.println("player " + HexBoard.get(cell).val + " contains a chain of " + walkChain(cell));
        switchPlayer();
    }

    public HexCell add(HexCell a, HexCell b) {
        return new HexCell(a.q + b.q, a.r + b.r, a.s + b.s);
    }

    public HexCell subtract(HexCell a, HexCell b)
    {
        return new HexCell(a.q - b.q, a.r - b.r, a.s - b.s);
    }

    public boolean legal(HexCell cell, Player player) {
        if (HexBoard.containsKey(cell)) {
            System.out.println("Cell occupied by player " + HexBoard.get(cell));
            return false;
        }

        for (HexCell direction : directions) {
            HexCell neighborAdd = add(cell, direction);
            HexCell neighborSubtract = subtract(cell, direction);

            if (HexBoard.containsKey(neighborAdd)) {
                int neighborPlayerVal = HexBoard.get(neighborAdd).val;
                if (neighborPlayerVal == player.val) {
                    System.out.println("Adjacent cell " + neighborAdd + " occupied by your own piece.");
                    return false;
                }
            }

            // Check neighborSubtract
            if (HexBoard.containsKey(neighborSubtract)) {
                int neighborPlayerVal = HexBoard.get(neighborSubtract).val;
                if (neighborPlayerVal == player.val) {
                    System.out.println("Adjacent cell " + neighborSubtract + " occupied by your own piece.");
                    return false;
                }
            }

        }

        System.out.println("Cell is free to occupy.");
        return true;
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
