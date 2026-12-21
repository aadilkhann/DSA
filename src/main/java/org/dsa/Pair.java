package org.dsa;

public class Pair {
    public int row,col,dist,k;

    public Pair(int row, int col, int dist, int k) {
        this.row = row;
        this.col = col;
        this.dist = dist;
        this.k = k;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getDist() {
        return dist;
    }

    public int getK() {
        return k;
    }
}
