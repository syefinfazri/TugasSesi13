public class GraphMatrix {
    static final int INF = 999;

    public static void main(String[] args) {
        int[][] graph = {
            {0,   5,   9,   INF},
            {5,   0,   3,   1},
            {9,   3,   0,   1},
            {INF, 1,   1,   0}
        };

        System.out.println("Matriks Ketetanggaan:");
        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph.length; j++) {
                System.out.print(graph[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
