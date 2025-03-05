package com.badlogic.hexagonalgrid.model;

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
}