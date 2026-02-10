import java.util.*;

class Codechef {
    public static void main(String[] args) throws Exception {
        FileIO.generateIO();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int k = sc.nextInt();
            int ans = 0;
            if (x % k == 0)
                System.out.println(0);
            else {
                // int res = 0;
                // add
                int add = k * ((x / k) + 1) - x;
                int left = n - x;
                if (left >= add)
                    ans = add;
                else
                    ans = (int) 1e9;
                // subtract
                int sub = x % k;

                ans = Math.min(sub, ans);
                System.out.println(ans);
            }

        }

    }
}
