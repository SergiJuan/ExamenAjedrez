import java.util.Arrays;

public class Board {

    private Piece[] whitePieces = new Piece[16];
    private Piece[] blackPieces = new Piece[16];

    private Piece[][] board = new Piece[8][8];

    public static final String	SANE				= "\u001B[0m";
    public static final String	BLACK				= "\u001B[30m";
    public static final String	WHITE				= "\u001B[37m";
    public static final String	BACKGROUND_BLACK	= "\u001B[100m";
    public static final String	BACKGROUND_WHITE	= "\u001B[47m";

    public static final char[] LETTERS = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};


    private String pieceSymbol;
    private Piece piece;
    private int counter = 15;

    public Board() {

        initDefaultPieces();
    }

    private void initDefaultPieces() {
        // 08 09 10 11 12 13 14 15
        // 00 01 02 03 04 05 06 07

        for (int i = 0; i < 16; i++) {
            if (i < 8) {
                whitePieces[i] = new Piece(TypeOfPiece.PAWN, Color.WHITE);
                blackPieces[i] = new Piece(TypeOfPiece.PAWN, Color.BLACK);
            }
            if (i == 8) {
                whitePieces[i] = new Piece(TypeOfPiece.TOWER, Color.WHITE);
                blackPieces[i] = new Piece(TypeOfPiece.TOWER, Color.BLACK);

                whitePieces[i+7] = new Piece(TypeOfPiece.TOWER, Color.WHITE);
                blackPieces[i+7] = new Piece(TypeOfPiece.TOWER, Color.BLACK);
            }
            if (i == 9) {
                whitePieces[i] = new Piece(TypeOfPiece.KNIGHT, Color.WHITE);
                blackPieces[i] = new Piece(TypeOfPiece.KNIGHT, Color.BLACK);

                whitePieces[i+5] = new Piece(TypeOfPiece.KNIGHT, Color.WHITE);
                blackPieces[i+5] = new Piece(TypeOfPiece.KNIGHT, Color.BLACK);
            }
            if (i == 10) {
                whitePieces[i] = new Piece(TypeOfPiece.BISHOP, Color.WHITE);
                blackPieces[i] = new Piece(TypeOfPiece.BISHOP, Color.BLACK);

                whitePieces[i+3] = new Piece(TypeOfPiece.BISHOP, Color.WHITE);
                blackPieces[i+3] = new Piece(TypeOfPiece.BISHOP, Color.BLACK);
            }
            if (i == 11) {
                whitePieces[i] = new Piece(TypeOfPiece.KING, Color.WHITE);
                blackPieces[i] = new Piece(TypeOfPiece.KING, Color.BLACK);

                whitePieces[i+1] = new Piece(TypeOfPiece.QUEEN, Color.WHITE);
                blackPieces[i+1] = new Piece(TypeOfPiece.QUEEN, Color.BLACK);
            }
        }
    }

    private boolean firstTime = true;

    private void initBoard(int i) {
        if (i < 2) {
            pieceSymbol = blackPieces[counter].getSymbol();
            piece = blackPieces[counter];
            counter--;
        }
        if (counter == -1) {
            counter = 0;
        }
        if (i > 5) {
            pieceSymbol = whitePieces[counter].getSymbol();
            piece = whitePieces[counter];
            counter++;
        }
    }

    public boolean movePiece(Movement movement) {
        String colSource = String.valueOf(movement.columSource);
        String colTarget = String.valueOf(movement.columTarget);

        if (movement.fileSource > 9 || movement.fileSource < 0 || LETTERS.toString().contains(colSource)) {
            return false;
        }

        if (movement.fileTarget > 9 || movement.fileTarget < 0 || LETTERS.toString().contains(colTarget)) {
            return false;
        }

        if (board[movement.fileSource][getColumInt(movement.columSource)] == null) {
            return false;
        }

        board[movement.fileTarget][getColumInt(movement.columTarget)] = board[movement.fileSource][getColumInt(movement.columSource)];
        board[movement.fileSource][getColumInt(movement.columSource)] = null;

        return true;
    }

    private int getColumInt(char colum) {
        for (int i = 0; i < LETTERS.length; i++) {
            if (LETTERS[i] == colum) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        boolean black = false;
        boolean checkblack = false;

        for (int i = 0; i < board.length; i++) {
            stringBuilder.append(8-i + " ");
            for (int j = 0; j < board[0].length; j++) {
                pieceSymbol = " ";
                piece = null;

                if (firstTime) {
                    initBoard(i);
                } else {
                    piece = board[i][j];
                    if (piece == null) {
                        pieceSymbol = " ";
                    } else {
                        pieceSymbol = piece.getSymbol();
                    }
                }




                if (!black) {
                    stringBuilder.append(BLACK + BACKGROUND_WHITE + " "+pieceSymbol+" " + SANE);
                    if (firstTime) {
                        board[i][j] = piece;
                    }
                    black = true;
                } else {
                    stringBuilder.append(BLACK + BACKGROUND_BLACK + " "+pieceSymbol+" " + SANE);
                    if (firstTime) {
                        board[i][j] = piece;
                    }
                    black = false;
                }

            }

            if (!checkblack) {
                black = true;
                checkblack = true;
            } else {
                black = false;
                checkblack = false;
            }
            stringBuilder.append("\n");
        }
        firstTime = false;

        stringBuilder.append("  ");
        for (int i = 0; i < 8; i++) {
            stringBuilder.append(" "+ LETTERS[i] + " ");

        }
        stringBuilder.append("\n");

        return stringBuilder.toString();
    }
}
