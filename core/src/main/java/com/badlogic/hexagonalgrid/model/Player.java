package com.badlogic.hexagonalgrid.model;

/**
 * Used in {@link Board} for storing information.
 *
 * <p>
 * Public variable used to track which players turn it is.
 * Stored as an integer value of either 1 or 2.
 * </p> 
 */
public class Player {
    public static int val;
    public Player(int val) {
        this.val = val;
    }
}