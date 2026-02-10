import java.io.File;
import java.util.*;

public class Atcoder {
    static class Node {
        int index, count;
        List<Integer> path;

        Node(int index, int count, List<Integer> path) {
            this.index = index;
            this.count = count;
            this.path = path;
        }
    }

    public static int solve(int[] arr) {
        int n = arr.length;
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0, 1, new ArrayList<>(List.of(0))));
        boolean[] visited = new boolean[n];

        while (!q.isEmpty()) {
            Node node = q.poll();
            int idx = node.index;

            if (idx == n - 1) {
                // Print path if needed: uncomment below
                // for (int p : node.path) System.out.print((p + 1) + " ");
                // System.out.println();
                return node.count;
            }
            Arrays.sort(arr);
            for (int j = idx + 1; j < n; j++) {
                if (arr[j] <= 2L * arr[idx]) {
                    if (!visited[j]) {
                        visited[j] = true;
                        List<Integer> newPath = new ArrayList<>(node.path);
                        newPath.add(j);
                        q.add(new Node(j, node.count + 1, newPath));
                    }
                }
            }
        }

        return -1;
    }

    // Driver
    public static void main(String[] args) {
        FileIO.generateIO();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] dominoes = new int[n];
            for (int i = 0; i < n; i++) {
                dominoes[i] = sc.nextInt();
            }

            System.out.println(solve(dominoes));
        }

    }
}
