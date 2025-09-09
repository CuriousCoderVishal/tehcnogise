package io.technogise.chess;

import io.technogise.chess.model.PieceType;
import io.technogise.chess.model.Position;
import io.technogise.chess.service.MoveService;

import java.util.Scanner;

public class ChessApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter input (e.g. King, D5): ");
        String input = sc.nextLine().trim();

        String[] parts = input.split(",");
        if (parts.length != 2) {
            System.out.println("Invalid input. Expected format: Piece, Position");
            return;
        }

        PieceType type = PieceType.valueOf(parts[0].trim().toUpperCase());
        Position start = Position.from(parts[1].trim().toUpperCase());

        MoveService service = new MoveService();
        System.out.println(service.generateMoves(type, start));
    }
}