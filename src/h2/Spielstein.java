package h2;

public class Spielstein {

    private int currentRow;
    private int currentCol;
    private Spielbrett brett;
    
    public int getCurrentRow() {
        return currentRow;
    }
    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }
    public int getCurrentCol() {
        return currentCol;
    }
    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }
    public Spielbrett getBrett() {
        return brett;
    }
    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }


    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
       this.currentRow = indexRow;
        this.currentCol = indexCol;
        this.brett = brett;
    }

    private boolean movesOut () {
    Feld feld = brett.getBrett()[currentRow][currentCol];
    char dir = feld.getDirection();
    int dim = brett.getDim();

    if (dir == 'U') return currentRow == 0;
    if (dir == 'D') return currentRow == dim - 1;
    if (dir == 'L') return currentCol == 0;
    if (dir == 'R') return currentCol == dim - 1;

    return false;
    
    }


    public void go (int n) {
        for (int i = 0; i < n; i++) {

            if (movesOut()) {
            return;   
        }
        Feld feld = brett.getBrett()[currentRow][currentCol];

        
        if (feld.isBoese()) {
            continue;
        }

        char dir = feld.getDirection();

        int nextRow = currentRow;
        int nextCol = currentCol;

        if (dir == 'U') nextRow--;
        else if (dir == 'D') nextRow++;
        else if (dir == 'L') nextCol--;
        else if (dir == 'R') nextCol++;

        
        int dim = brett.getDim();
        if (nextRow < 0 || nextRow >= dim || nextCol < 0 || nextCol >= dim) {
            continue;
        }
        currentRow = nextRow;
        currentCol = nextCol;
    }
}
}
