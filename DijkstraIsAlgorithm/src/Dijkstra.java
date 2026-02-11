import java.util.ArrayList;
import java.util.HashMap;

public class Dijkstra {
    public static HashMap<String, Integer> findPeaks(int[][] matrix, ArrayList<String> peaks, String startPeak) {
        HashMap<String, Integer> result = createResult(peaks, startPeak);
        ArrayList<String> stack = new ArrayList<>();
        stack.add(startPeak);
        ArrayList<String> skipPeaks = new ArrayList<>();

        while (!stack.isEmpty()) {
            skipPeaks.add(stack.getFirst());

            for (int i = 0; i < matrix.length; i++) {
                if (!skipPeaks.contains(peaks.get(i))) {
                    if (matrix[peaks.indexOf(stack.getFirst())][i] != Integer.MAX_VALUE) {
                        if (result.get(peaks.get(i)) > result.get(stack.getFirst()) + matrix[peaks.indexOf(stack.getFirst())][i]) {
                            result.replace(peaks.get(i), result.get(stack.getFirst()) + matrix[peaks.indexOf(stack.getFirst())][i]);
                            if (!stack.contains(peaks.get(i))) {
                                stack.addLast(peaks.get(i));
                            }
                        }
                    }
                }
            }
            stack.remove(0);
            stack = sorted(stack, result);
        }

        return result;
    }

    private static HashMap<String, Integer> createResult(ArrayList<String> peaks, String startPeak) {
        HashMap<String, Integer> result = new HashMap<>();

        for (String peak : peaks) {
            if (!startPeak.equals(peak)) {
                result.put(peak, Integer.MAX_VALUE);
            }
            else {
                result.put(peak, 0);
            }
        }

        return result;
    }

    private static ArrayList<String> sorted(ArrayList<String> stack, HashMap<String, Integer> result) {
        for (int i = 0; i < stack.size(); i++) {
            for (int j = 0; j < stack.size() - 1; j++) {
                if (!(i == j)) {
                    if (result.get(stack.get(j)) > result.get(stack.get(j+1))) {
                        stack.add(j, stack.remove(j+1));
                        break;
                    }
                }
            }
        }

        return stack;
    }
}