package io.technogise.chess.service;

import io.technogise.chess.model.Direction;
import io.technogise.chess.model.PieceType;
import io.technogise.chess.model.Position;

import java.util.ArrayList;
import java.util.List;

public class MoveService {

    public List<Position> generateMoves(PieceType type, Position start) {

        if (start == null)
            return new ArrayList<>();

        if(type == null)
            return new ArrayList<>();

        return switch (type) {
            case KING -> generateKingMoves(start);
            case QUEEN -> generateQueenMoves(start);
            case PAWN -> generatePawnMoves(start);
        };
    }

    private List<Position> generateKingMoves(Position start) {
        List<Position> moves = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            Position next = Position.at(start.file() + dir.df(), start.rank() + dir.dr());
            if (next != null) moves.add(next);
        }
        return moves;
    }

    private List<Position> generateQueenMoves(Position start) {
        List<Position> moves = new ArrayList<>();
        for (Direction dir : Direction.values()) {
            int f = start.file();
            int r = start.rank();
            while (true) {
                f += dir.df();
                r += dir.dr();
                Position next = Position.at(f, r);
                if (next == null) break;
                moves.add(next);
            }
        }
        return moves;
    }

    private List<Position> generatePawnMoves(Position start) {
        List<Position> moves = new ArrayList<>();
        Position next = Position.at(start.file(), start.rank() + 1);
        if (next != null) moves.add(next);
        return moves;
    }
}