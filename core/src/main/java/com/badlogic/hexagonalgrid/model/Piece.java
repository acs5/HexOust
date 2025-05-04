package com.badlogic.hexagonalgrid.model;
    
/**
 * Used in {@link Board} for storing information.
 *
 * <p>
 * The key for {@code #HexBoard} hashmap
 * stores the player who controlls the cell and the length of the chain that the cell is in as cached information.
 * </p> 
 */
public class Piece {
    public int val;
    public int chain;
    public Piece(int val, int chain) {
        this.val = val;
        this.chain = chain;
    }
}