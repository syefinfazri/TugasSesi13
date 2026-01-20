public class FloydWarshallKampus {
    static final int INF = 999;

    public static void main(String[] args) {
        int[][] dist = {
            {0,   4,   7,   INF, INF},
            {4,   0,   2,   5,   INF},
            {7,   2,   0,   1,   INF},
            {INF, 5,   1,   0,   3},
            {INF, INF, INF, 3,   0}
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

        System.out.println("Jarak Terpendek Antar Gedung:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
