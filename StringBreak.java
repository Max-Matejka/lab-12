import java.util.*;


public class StringBreak {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();

        int[] points = new int[m + 2];        // 0, the breaks, n
        for (int a = 1; a <= m; a++) points[a] = in.nextInt();
        points[m + 1] = n;
        Arrays.sort(points);

        int size = m + 2;
        int[][] cost = new int[size][size];   // cheapest cost for each stretch
        int[][] best = new int[size][size];   // which break to make first

        // stretch = how many gaps between point i and point j (1 = no breaks inside)
        for (int stretch = 2; stretch < size; stretch++) {
            for (int i = 0; i + stretch < size; i++) {
                int j = i + stretch;

                int cheapest = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) {          // try each break as the first
                    int total = cost[i][k] + cost[k][j];
                    if (total < cheapest) {
                        cheapest = total;
                        best[i][j] = k;
                    }
                }
                cost[i][j] = (points[j] - points[i]) + cheapest;

                // print this subproblem
                System.out.println("pieces from " + points[i] + " to " + points[j]
                        + " (length " + (points[j] - points[i]) + "): cost "
                        + cost[i][j] + ", first break at " + points[best[i][j]]);
            }
        }

        System.out.println();
        System.out.println("Minimum cost: " + cost[0][size - 1]);
        System.out.print("Break order: ");
        printOrder(points, best, 0, size - 1);
        System.out.println();
    }

    // First break, then the left part, then the right part.
    static void printOrder(int[] points, int[][] best, int i, int j) {
        if (j - i < 2) return;                // no breaks inside
        int k = best[i][j];
        System.out.print(points[k] + " ");
        printOrder(points, best, i, k);
        printOrder(points, best, k, j);
    }
}
// // 7 lab-12 % javac StringBreak.java this is output
// echo "30 5 2 5 9 12 18" | java StringBreak
// pieces from 0 to 5 (length 5): cost 5, first break at 2
// pieces from 2 to 9 (length 7): cost 7, first break at 5
// pieces from 5 to 12 (length7): cost 7, first break at 9
// pieces from 9 to 18 (length9): cost 9, first break at 12
// pieces from 12 to 30 (length 18): cost 18, first break at 18
// pieces from 0 to 9 (length 9): cost 14, first break at 5
// pieces from 2 to 12 (length10): cost 17, first break at 5
// pieces from 5 to 18 (length13): cost 20, first break at 12
// pieces from 9 to 30 (length21): cost 30, first break at 18
// pieces from 0 to 12 (length12): cost 24, first break at 5
// pieces from 2 to 18 (length16): cost 32, first break at 9
// pieces from 5 to 30 (length25): cost 45, first break at 18
// pieces from 0 to 18 (length18): cost 41, first break at 9
// pieces from 2 to 30 (length28): cost 60, first break at 18
// pieces from 0 to 30 (length30): cost 71, first break at 18

// Minimum cost: 71
// Break order: 18 9 5 2 12 
