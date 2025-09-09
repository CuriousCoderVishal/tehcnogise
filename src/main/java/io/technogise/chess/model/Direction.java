package io.technogise.chess.model;

public enum Direction {
    LEFT(-1, 0),
    RIGHT(1, 0),
    UP(0, 1),
    DOWN(0, -1),
    UP_LEFT(-1, 1),
    UP_RIGHT(1, 1),
    DOWN_LEFT(-1, -1),
    DOWN_RIGHT(1, -1);

    private final int df;
    private final int dr;

    Direction(int df, int dr) {
        this.df = df;
        this.dr = dr;
    }

    public int df() { return df; }
    public int dr() { return dr; }
}