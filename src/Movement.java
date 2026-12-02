public class Movement {
    public Piece piece;

    public char columSource;
    public int fileSource;

    public char columTarget;
    public int fileTarget;

    public Movement(Piece piece, char columSource, int fileSource, char columTarget, int fileTarget) {
        this.piece = piece;

        this.columSource = columSource;
        this.fileSource = 8 - fileSource;
        this.columTarget = columTarget;
        this.fileTarget = 8 - fileTarget;
    }

    @Override
    public String toString() {
        return piece + " from " + columSource+fileSource + " to " + columTarget+fileTarget;
    }
}
