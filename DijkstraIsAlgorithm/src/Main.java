void main() {
    int INF = Integer.MAX_VALUE;
    ArrayList<String> peaks = new ArrayList<>();
    Collections.addAll(peaks, "A", "B", "C", "D", "E", "F");
    int[][] matrix = {
            {0, 7, 9, INF, INF, 14},
            {7, 0, 10, 15, INF, INF},
            {9, 10, 0, 11, INF, 2},
            {INF, 15, 11, 0, 6, INF},
            {INF, INF, INF, 6, 0, 9},
            {14, INF, 2, INF, 9, 0}};

    Map<String, Integer> result = Dijkstra.findPeaks(matrix, peaks, "A");

    System.out.println(result);
}