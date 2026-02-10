import java.util.*;

public class Codeforces {
    public static void main(String[] args) {
        FileIO.generateIO();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int h = sc.nextInt();
            int l = sc.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = sc.nextInt();

            Map<Integer, Integer> mp = new HashMap<>();
            for (int i : arr)
                mp.put(i, mp.getOrDefault(i, 0) + 1);
            int cnt = 0;
            for (int values : mp.values()) {

            }
            System.out.println(cnt);
        }
    }

}