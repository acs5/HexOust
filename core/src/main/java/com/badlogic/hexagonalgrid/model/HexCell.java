package com.badlogic.hexagonalgrid.model;

import java.util.ArrayList;
import java.util.Objects;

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        HexCell hexCell = (HexCell) obj;
        return q == hexCell.q && r == hexCell.r && s == hexCell.s;
    }

    @Override
    public int hashCode() {
        return Objects.hash(q, r, s);
    }
    @Override
    public String toString() {
        return "HexCell(" + q + "," + r + "," + s + ")";
    }
    /*
    public int length() {
        return (int)((Math.abs(q) + Math.abs(r) + Math.abs(s)) / 2);
    }
    */
}

