public class FloydWarshall {
    static final int INF = 999;

    public static void main(String[] args) {
        int[][] dist = {
            {0,   5,   9,   INF},
            {5,   0,   3,   1},
            {9,   3,   0,   1},
            {INF, 1,   1,   0}
        };

        int n = dist.length;

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("Matriks Jarak Terpendek:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }
}