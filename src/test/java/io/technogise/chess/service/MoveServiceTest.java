package io.technogise.chess.service;


import io.technogise.chess.model.PieceType;
import io.technogise.chess.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MoveServiceTest {

    private final MoveService moveService = new MoveService();

    //  Positive tests
    @Test
    void pawnMovesForwardByOne() {
        Position start = Position.from("G1");
        List<Position> moves = moveService.generateMoves(PieceType.PAWN, start);

        assertEquals(1, moves.size());
        assertTrue(moves.contains(Position.from("G2")));
    }

    @Test
    void kingHasEightMovesInCenter() {
        Position start = Position.from("D5");
        List<Position> moves = moveService.generateMoves(PieceType.KING, start);

        assertEquals(8, moves.size());
        assertTrue(moves.contains(Position.from("C4")));
        assertTrue(moves.contains(Position.from("E6")));
    }

    @Test
    void kingHasThreeMovesInCorner() {
        Position start = Position.from("A1");
        List<Position> moves = moveService.generateMoves(PieceType.KING, start);

        assertEquals(3, moves.size());
        assertTrue(moves.contains(Position.from("A2")));
        assertTrue(moves.contains(Position.from("B1")));
        assertTrue(moves.contains(Position.from("B2")));
    }

    @Test
    void queenMovesInAllDirections() {
        Position start = Position.from("E4");
        List<Position> moves = moveService.generateMoves(PieceType.QUEEN, start);

        // Horizontal extremes
        assertTrue(moves.contains(Position.from("A4")));
        assertTrue(moves.contains(Position.from("H4")));

        // Vertical extremes
        assertTrue(moves.contains(Position.from("E1")));
        assertTrue(moves.contains(Position.from("E8")));

        // Diagonal extremes
        assertTrue(moves.contains(Position.from("A8")));
        assertTrue(moves.contains(Position.from("H1")));
    }

    //  Negative tests
    @Test
    void invalidPositionReturnsNull() {
        Position invalid = Position.from("Z9");
        assertNull(invalid);
    }

    @Test
    void nullPieceReturnsEmptyMoves() {
        Position start = Position.from("D4");
        List<Position> moves = moveService.generateMoves(null, start);

        assertNotNull(moves);
        assertTrue(moves.isEmpty());
    }

    @Test
    void nullPositionReturnsEmptyMoves() {
        List<Position> moves = moveService.generateMoves(PieceType.KING, null);

        assertNotNull(moves);
        assertTrue(moves.isEmpty());
    }

    @Test
    void pawnAtLastRankHasNoMoves() {
        Position start = Position.from("H8");
        List<Position> moves = moveService.generateMoves(PieceType.PAWN, start);

        assertTrue(moves.isEmpty());
    }

    @Test
    void queenAtCornerStillValidMovesWithinBoard() {
        Position start = Position.from("A1");
        List<Position> moves = moveService.generateMoves(PieceType.QUEEN, start);

        assertFalse(moves.isEmpty());
        assertTrue(moves.contains(Position.from("A8"))); // vertical
        assertTrue(moves.contains(Position.from("H1"))); // horizontal
        assertTrue(moves.contains(Position.from("H8"))); // diagonal
        assertFalse(moves.contains(Position.from("Z9"))); // out of board should never exist
    }
}
