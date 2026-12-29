import java.util.*;
public class TwoDStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String a = sc.next();
            String b = sc.next();
            int n = a.length();
            int m = b.length();
            int[] pa = new int[n + 1];
            int[] pb = new int[m + 1];
            for (int i = 1; i <= n; i++) {
                pa[i] = (pa[i - 1] + a.charAt(i - 1) - '0') % 10;
            }
            for (int j = 1; j <= m; j++) {
                pb[j] = (pb[j - 1] + b.charAt(j - 1) - '0') % 10;
            }
            int NEG = -1000000000;
            int[][] best = new int[10][m + 1];
            for (int d = 0; d < 10; d++) {
                Arrays.fill(best[d], NEG);
            }
            for (int j = 0; j <= m; j++) {
                best[0][j] = 0;
            }
            int[] cur = new int[m + 1];
            int[] diff = new int[m + 1];
            for (int i = 1; i <= n; i++) {
                Arrays.fill(cur, NEG);
                for (int j = 1; j <= m; j++) {
                    diff[j] = (pa[i] - pb[j] + 10) % 10;
                    if (best[diff[j]][j - 1] != NEG) {
                        cur[j] = best[diff[j]][j - 1] + 1;
                    }
                }
                for (int d = 0; d < 10; d++) {
                    int running = NEG;
                    for (int j = 1; j <= m; j++) {
                        running = Math.max(running, best[d][j - 1]);
                        if (diff[j] == d) {
                            running = Math.max(running, cur[j]);
                        }
                        best[d][j] = Math.max(best[d][j], running);
                    }
                }
            }
            System.out.println(cur[m] < 0 ? -1 : cur[m]);
        }
        sc.close();
    }
}
