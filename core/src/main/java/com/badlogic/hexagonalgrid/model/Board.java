package com.badlogic.hexagonalgrid.model;

import java.util.HashMap;

public class Board {
    //hashmap to store the state of each cell with the cell coordinates as the key and the player type as the value
    public static HashMap<HexCell, Player> HexBoard = new HashMap<>();
    private static Player player;

    public static int getPlayer(){
        return player.val;
    }

    //constructor for board
    public Board() {
        this.HexBoard = new HashMap<>();
        this.player = new Player(1);
    }

    //check if a cell is occupied, returns the player object of who controlls the cell if occupied otherwise returns null if empty
    public Player occupied(HexCell cell) {
        return HexBoard.get(cell);
    }

    // changes player
    public static void switchPlayer() {
        player.val = (player.val == 1) ? 2 : 1;
        System.out.println("This is now player " + player.val);
    }

    //links a location in the hashmap to the player who made the move with the cell coordinates as the key
    public void move(HexCell cell, Player p) {
        HexBoard.put(cell, p);
        switchPlayer();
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
