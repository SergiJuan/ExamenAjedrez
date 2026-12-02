public class Piece {

    private TypeOfPiece typeOfPiece;
    private Color color;
    public Piece (TypeOfPiece typeOfPiece, Color color) {
        this.typeOfPiece = typeOfPiece;
        this.color = color;
    }

    public String getSymbol() {
        if (color == Color.BLACK) {
            switch (typeOfPiece) {
                case KING -> {
                    return "♛";
                }
                case QUEEN -> {
                    return "♚";
                }
                case KNIGHT -> {
                    return "♞";
                }
                case TOWER -> {
                    return "♜";
                }
                case BISHOP -> {
                    return "♝";
                }
                case PAWN -> {
                    return "♟\uFE0E";
                }
            }
        } else {
            switch (typeOfPiece) {
                case KING -> {
                    return "♕";
                }
                case QUEEN -> {
                    return "♔";
                }
                case KNIGHT -> {
                    return "♘";
                }
                case TOWER -> {
                    return "♖";
                }
                case BISHOP -> {
                    return "♗";
                }
                case PAWN -> {
                    return "♙";
                }
            }
        }
        return "";
    }

    @Override
    public String toString() {
        return color.toString() + typeOfPiece.toString();
    }

}
