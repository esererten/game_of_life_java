package life;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Life {
    /**
     * This class, along with the Cell class, represent the Model in the MVC pattern
     */
    private final Cell[][] universe;

    public Life(int N) {
        universe = new Cell[N][N];

        Random random = new Random();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (random.nextBoolean()) {
                    universe[i][j] = new Cell("O");
                } else {
                    universe[i][j] = new Cell(" ");
                }
            }
        }
    }

    public Cell[][] getUniverse() {
        return universe;
    }

    public void printUniverse() {
        int N = universe.length;
        for (Cell[] cells : universe) {
            for (int j = 0; j < N; j++) {
                System.out.print(cells[j].getState());
            }
            System.out.println();
        }
        System.out.println("--------------------------------");
    }

    public Life copyLife() {
        int N = this.universe.length;
        Life result = new Life(N);
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                result.getUniverse()[i][j] = new Cell(this.universe[i][j].getState());
            }
        }
        return result;
    }

    public void resetValues(Life source) {
        int N = source.universe.length;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                this.getUniverse()[i][j].setState(source.getUniverse()[i][j].getState());
            }
        }
    }

    public int getNumberOfAliveCells() {
        int result = 0;
        int N = universe.length;
        for (Cell[] cells : universe) {
            for (int j = 0; j < N; j++) {
                if (cells[j].isAlive()) {
                    result++;
                }
            }
        }
        return result;
    }

    public static Life getMPlusFirstGeneration(Life life, int M) {
        if (M <= 0) {
            return life;
        }

        // neighbors of the cell
        int N = life.getUniverse().length;

        List<List<Cell>> neighbors = new ArrayList<>();

        Set<Integer> steps = Set.of(-1, 0, 1);
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                // for each index, find all neighbors
                neighbors.add(new ArrayList<>());
                int currentIndex = neighbors.size() - 1;
                for (int row : steps) {
                    for (int column : steps) {
                        if (row != 0 || column != 0) {
                            int rowIndex = getNeighborIndex(i, row, N);
                            int columnIndex = getNeighborIndex(j, column, N);

                            neighbors.get(currentIndex).add(life.getUniverse()[rowIndex][columnIndex]);
                        }
                    }
                }
            }
        }

        // calculate the number of live neighbors for each cell
        List<Integer> liveNeighbors = neighbors.stream()
                .map(x -> x.stream().mapToInt(y -> y.isAlive() ? 1: 0).sum())
                .toList();

        // evolution rules
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int numberOfLiveNeighbors = liveNeighbors.get(universeIndexToListIndex(i, j, N));

                if (life.getUniverse()[i][j].isAlive()) {
                    // survives if number of live neighbors is 2 or 3, dies otherwise
                    if (!Set.of(2, 3).contains(numberOfLiveNeighbors)) {
                        life.getUniverse()[i][j].setState(" ");
                    }
                } else {
                    // reborn if number of live neighbors is 3
                    if (numberOfLiveNeighbors == 3) {
                        life.getUniverse()[i][j].setState("O");
                    }
                }
            }
        }

        // move to the next generation
        return getMPlusFirstGeneration(life, M - 1);
    }

    private static int getNeighborIndex(int index, int step, int size) {
        int destinationIndex = index + step;
        return destinationIndex < 0 ? destinationIndex + size : destinationIndex == size ? destinationIndex % size : destinationIndex;
    }

    private static int universeIndexToListIndex(int i, int j, int N) {
        return i * N + j;
    }
}
