package com.badlogic.hexagonalgrid.model;

import java.util.Objects;

/**
 * Information Storage Objects.
 *
 * <p>
 *     Main key used in {@link Board}'s hashmap
 *     Holds coordinate values of the piece.
 * </p>
 */

public class HexCell {
    public final int q;
    public final int r;
    public final int s;

    // hexcell object q,r,s are coordinates p is value of player 1 is monster 2 is human
    public HexCell(int q, int r, int s) {
        this.q = q;
        this.r = r;
        this.s = s;
        if (q + r + s != 0) throw new IllegalArgumentException("q + r + s must be 0");
//        if (Math.abs(q) + Math.abs(r) + Math.abs(s) > 12) throw new IllegalArgumentException("|q| + |r| + |s| must not exceed 12");
    }

    /**
     * Checks to see if the object given equal to the hexcell
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        HexCell hexCell = (HexCell) obj;
        return q == hexCell.q && r == hexCell.r && s == hexCell.s;
    }

    /**
     * returns the hashcode of the hexcell
     */
    @Override
    public int hashCode() {
        return Objects.hash(q, r, s);
    } 

    /**
     * Returns the value of the hexcell as a string
     */
    @Override
    public String toString() {
        return "HexCell(" + q + "," + r + "," + s + ")";
    }

}

