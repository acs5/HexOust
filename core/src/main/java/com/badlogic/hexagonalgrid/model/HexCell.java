package com.badlogic.hexagonalgrid.model;
public class HexCell {
    public final int q;
    public final int r;
    public final int s;
    public final int p;

    // hexcell object q,r,s are coordinates p is value of player 1 is monster 2 is human
    public HexCell(int q, int r, int s, int p) {
        this.q = q;
        this.r = r;
        this.s = s;
        this.p = p;
        if (q + r + s != 0) throw new IllegalArgumentException("q + r + s must be 0");
        if (p != 1 || p != 2) throw new IllegalArgumentException("player value must be either 1 or 2");
        if (Math.abs(q) + Math.abs(r) + Math.abs(s) > 12) throw new IllegalArgumentException("|q| + |r| + |s| must not exceed 12");
    }

    /*
    public HexCell add(HexCell b) {
        return new HexCell(q + b.q, r + b.r, s + b.s, p);
    }

    public int length() {
        return (int)((Math.abs(q) + Math.abs(r) + Math.abs(s)) / 2);
    }

    static public ArrayList<HexCell> directions = new ArrayList<HexCell>(){{add(new HexCell(1, 0, -1, 0)); add(new HexCell(1, -1, 0, 0)); add(new HexCell(0, -1, 1, 0)); add(new HexCell(-1, 0, 1, 0)); add(new HexCell(-1, 1, 0, 0)); add(new HexCell(0, 1, -1, 0));}};
    */
}
