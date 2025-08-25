import java.util.ArrayList;

import java.util.List;

public class OverLapping {
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        List<Integer[][]> result = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {
            for (int j = 0; j < 2; j++) {
                if (intervals[i][j] <= intervals[i + 1][0]) {
                    
                }
            }

        }
    }
}