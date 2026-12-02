public class Game {
    private Board board;
    private Movement[] movements;

    private int numMoviments;

    public Game() {
        board = new Board();
        movements = new Movement[2000];

        numMoviments = 0;

        for (int i = 0; i < movements.length; i++) {
            movements[i] = null;
        }
    }

    public void movePiece(Movement movement) {
        if (board.movePiece(movement)) {
            movements[numMoviments] = movement;
            numMoviments++;
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < numMoviments; i++) {
            stringBuilder.append(movements[i] + ", ");
        }

        return board.toString() + "\n" + "Lista de movimientos: " + stringBuilder + "\n";
    }
}