package io.technogise.chess.model;

import java.util.Objects;

public class Position {
    private final int file; // column (1-8)
    private final int rank; // row (1-8)

    private Position(int file, int rank) {
        this.file = file;
        this.rank = rank;
    }

    public static Position at(int file, int rank) {
        if (file < 1 || file > 8 || rank < 1 || rank > 8) return null;
        return new Position(file, rank);
    }

    public static Position from(String pos) {
        char fileChar = pos.charAt(0);
        int file = fileChar - 'A' + 1;
        int rank = Character.getNumericValue(pos.charAt(1));
        return at(file, rank);
    }

    public int file() { return file; }
    public int rank() { return rank; }

    @Override
    public String toString() {
        return "" + (char)('A' + file - 1) + rank;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position that = (Position) o;
        return this.file == that.file && this.rank == that.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(file, rank);
    }

}