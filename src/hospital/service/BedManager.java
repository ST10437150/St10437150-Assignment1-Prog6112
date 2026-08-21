package hospital.service;

public class BedManager {
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private String[][] beds;
    private boolean[][] occupied;
    private String[][] occupant;

    public BedManager() {
        beds = new String[ROWS][COLS];
        occupied = new boolean[ROWS][COLS];
        occupant = new String[ROWS][COLS];

        int bedNum = 1;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                beds[i][j] = String.format("B%02d", bedNum);
                bedNum++;
            }
        }
    }

    public boolean allocateBed(String bedCode, String patientId) {
        int[] pos = findBedPosition(bedCode);
        if (pos == null) return false;
        if (occupied[pos[0]][pos[1]]) return false;

        occupied[pos[0]][pos[1]] = true;
        occupant[pos[0]][pos[1]] = patientId;
        return true;
    }

    public boolean releaseBed(String bedCode) {
        int[] pos = findBedPosition(bedCode);
        if (pos == null) return false;
        if (!occupied[pos[0]][pos[1]]) return false;

        occupied[pos[0]][pos[1]] = false;
        occupant[pos[0]][pos[1]] = null;
        return true;
    }

    public boolean hasAvailableBed() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (!occupied[i][j]) return true;
        return false;
    }

    public String findFirstAvailableBed() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (!occupied[i][j]) return beds[i][j];
        return null;
    }

    public void displayWardLayout() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                String status = occupied[i][j] ? "[X]" : "[ ]";
                System.out.print(beds[i][j] + status + "  ");
            }
            System.out.println();
        }
    }

    public void displayAvailableBeds() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (!occupied[i][j]) System.out.println(beds[i][j]);
    }

    public void displayOccupiedBeds() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (occupied[i][j]) System.out.println(beds[i][j] + " -> Patient: " + occupant[i][j]);
    }

    public int countOccupied() {
        int count = 0;
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (occupied[i][j]) count++;
        return count;
    }

    public int getTotalBeds() {
        return ROWS * COLS;
    }

    private int[] findBedPosition(String bedCode) {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                if (beds[i][j].equalsIgnoreCase(bedCode)) return new int[]{i, j};
        return null;
    }
}