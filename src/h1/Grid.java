package h1;

public class Grid {
 private Cell [] [] gridArray;

 public Cell[][] getGridArray() {
    return gridArray;
 }

 public void setGridArray(Cell[][] gridArray) {
    this.gridArray = gridArray;
 }

public Grid (Cell[] cells, int gridRows, int gridCols) {
    gridArray = new Cell [gridRows] [gridCols];

    for (int i=0; i < gridRows; i++) {
        for (int j=0; j < gridCols; j++) {
            gridArray[i][j]= new Cell (i, j);
        }
    }
    if (cells != null) {
    for (Cell c : cells) {
    int r = c.getIndexRow();
    int col = c.getIndexCol();

    if (r >= 0 && r < gridRows && col >= 0 && col < gridCols) {
        gridArray[r][col].setAlive(true);
    }
} }

    for (int i = 0; i < gridRows; i++) {
    for (int j = 0; j < gridCols; j++) {
        gridArray[i][j].countLivingNeighbors(gridArray);
    }
}
}

public void computeNextGen () {
    for (int i = 0; i < gridArray.length; i++) {
    for (int j = 0; j < gridArray[i].length; j++) {
      Cell cell = gridArray[i][j];
   int n = cell.getNumlivingNeighbors();
   boolean alive =cell.isAlive();

   boolean nextAlive;
   if (alive) {
    nextAlive = (n ==2 || n == 3);
   } else {
    nextAlive = (n==3);
   }
   cell.setAliveNextGen(nextAlive);
}
    }
   for (int i = 0; i < gridArray.length; i++) {
    for (int j = 0; j < gridArray[i].length; j++) {
      Cell cell = gridArray[i][j];
      cell.setAlive(cell.isAliveNextGen());   
    }
  }
}

public void computeGeneration(int n) {
    for (int k = 0; k < n; k++) {
        computeNextGen();
    }
}
  }



