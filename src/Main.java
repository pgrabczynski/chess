import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    enum Figure {
        PAWN, BISHOP, ROOK, KNIGHT, KING, QUEEN,
    }

    enum Color {
        BLACK, WHITE,
    }

    static class Coord {
        public int row, column;

        public Coord(int row, int column) {
            this.column = column;
            this.row = row;
        }
    };

    static class Piece {
        Color color;
        Figure figure;

        public Piece(Figure figure, Color color) {
            this.color = color;
            this.figure = figure;
        }

        public String toString() {
            char str[] = new char[2];
            switch (color) {
                case Color.BLACK:
                    str[0] = 'b';
                    break;
                case Color.WHITE:
                    str[0] = 'w';
                    break;
            }
            switch (figure) {
                case Figure.PAWN:
                    str[1] = 'p';
                    break;
                case Figure.BISHOP:
                    str[1] = 'b';
                    break;
                case Figure.ROOK:
                    str[1] = 'r';
                    break;
                case Figure.KNIGHT:
                    str[1] = 'k';
                    break;
                case Figure.KING:
                    str[1] = 'K';
                    break;
                case Figure.QUEEN:
                    str[1] = 'q';
                    break;

            }
            return new String(str);
        }

        static final int max_possible_moves = 27;

        private List<Coord> getMoveKing(int col, int row) {
            var list = new ArrayList<Coord>(max_possible_moves);

            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; i++) {
                    if (j == 0 && i == 0) {
                        continue;
                    }

                    var new_col = col + i;
                    var new_row = row + j;
                    var out_of_bounds = new_col > 7 || new_col < 0 || new_row > 7 || new_row < 0;
                    if (out_of_bounds) {
                        continue;
                    }

                    list.add(new Coord(new_row, new_col));
                }
            }

            var initial_row = (color == Color.WHITE) ? 0 : 7;
            if (row == initial_row && col == ) {
                
            }

            return list;
        }

        private List<Coord> getMovePawn(int col, int row) {
            var list = new ArrayList<Coord>(max_possible_moves);
            var direction = (color == Color.WHITE) ? 1 : -1;
            var initial_row = (color == Color.WHITE) ? 1 : 6;
            var end_row = (color == Color.WHITE) ? 7 : 0;

            var new_row = row + direction;
            for (int i = -1; i <= 1; i++) {            
            }

            list.add(null);

            return list;
        }

        public List<Coord> getMoves(int col, int row) {
            switch (figure) {
                case Figure.KING:
                    return getMoveKing(col, row);
                case Figure.PAWN:
                    return null;
                case Figure.BISHOP:
                    return null;
                case Figure.ROOK:
                    return null;
                case Figure.KNIGHT:
                    return null;
                case Figure.QUEEN:
                    return null;
            }
            return null;

        }
    }

    static class Chessboard {
        Piece[][] board;

        public Chessboard() {
            board = new Piece[8][8];
            board[0][0] = new Piece(Figure.ROOK, Color.WHITE);
            board[0][1] = new Piece(Figure.KNIGHT, Color.WHITE);
            board[0][2] = new Piece(Figure.BISHOP, Color.WHITE);
            board[0][3] = new Piece(Figure.QUEEN, Color.WHITE);
            board[0][4] = new Piece(Figure.KING, Color.WHITE);
            board[0][5] = new Piece(Figure.BISHOP, Color.WHITE);
            board[0][6] = new Piece(Figure.KNIGHT, Color.WHITE);
            board[0][7] = new Piece(Figure.ROOK, Color.WHITE);

            board[7][0] = new Piece(Figure.ROOK, Color.BLACK);
            board[7][1] = new Piece(Figure.KNIGHT, Color.BLACK);
            board[7][2] = new Piece(Figure.BISHOP, Color.BLACK);
            board[7][3] = new Piece(Figure.QUEEN, Color.BLACK);
            board[7][4] = new Piece(Figure.KING, Color.BLACK);
            board[7][5] = new Piece(Figure.BISHOP, Color.BLACK);
            board[7][6] = new Piece(Figure.KNIGHT, Color.BLACK);
            board[7][7] = new Piece(Figure.ROOK, Color.BLACK);

            for (int i = 0; i < 8; i++) {
                board[1][i] = new Piece(Figure.PAWN, Color.WHITE);
                board[6][i] = new Piece(Figure.PAWN, Color.BLACK);
            }
        }

        public Piece getPiece(int row, int column) {
            return board[column][row];
        }

        public void setPiece(int row, int column, Piece piece) {
            board[column][row] = piece;
        }

        public String toString() {
            var builder = new StringBuilder();

            builder.append("   ");
            for (char i = 'A'; i <= 'H'; i++) {
                builder.append(String.format(" %c ", i));
            }
            builder.append('\n');

            for (int i = 0; i < 8; i++) {
                builder.append(String.format(" %d ", i + 1));
                for (int j = 0; j < 8; j++) {
                    var str = (board[i][j] != null) ? board[i][j].toString() : "  ";
                    builder.append(" " + str);
                }
                builder.append(String.format(" %d \n", i + 1));
            }

            builder.append("   ");
            for (char i = 'A'; i <= 'H'; i++) {
                builder.append(String.format(" %c ", i));
            }
            builder.append('\n');

            return builder.toString();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        var chessboard = new Chessboard();

        System.out.println(chessboard);

        String piece = sc.nextLine();

        int rowIndex = piece.charAt(0) - '1';
        int columnIndex = piece.toUpperCase().charAt(1) - 'A';

        sc.close();
    }
}
