import java.util.Scanner;

public class vedic {
    static int c = 0;
    static int x;

    static int multi(int i, int[] m, int[] n, int y) {
        int s = 0;
        if (y == 1) {
            int j = 0;
            while (j < i) {
                s = s + (m[x - j - 1]) * (n[x - i + j]);
                j++;
            }
        } else {
            i = i % x;
            int j = 0;
            while (j < x - i) {
                s += (m[j]) * (n[x - i - j - 1]);
                j++;
            }
        }
        s += c;
        c = s / 10;
        s = s % 10;
        return s;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        String k1 = scanner.next();
        System.out.println("Enter the second number: ");
        String k2 = scanner.next();

        int start_s = (int) System.currentTimeMillis();
        int l = k1.length();
        int k = k2.length();
        x = Math.max(l, k);
        int[] m1 = new int[x];
        int[] m2 = new int[x];

        for (int v = x - 1; v >= 0; v--) {
            if (v >= x - l && v >= x - k) {
                m1[v] = k1.charAt(v - x + l) - '0';
                m2[v] = k2.charAt(v - x + k) - '0';
            } else if (l > k) {
                m1[v] = k1.charAt(v - x + l) - '0';
                m2[v] = 0;
            } else {
                m2[v] = k2.charAt(v - x + k) - '0';
                m1[v] = 0;
            }
        }

        int[] s = new int[l + k];
        s[0] = 0;

        for (int i = 1; i < l + k; i++) {
            if (i <= x) {
                s[l + k - i] = multi(i, m1, m2, 1);
            } else {
                s[l + k - i] = multi(i, m1, m2, 0);
            }
        }

        s[0] += c;
        int stop_s = (int) System.currentTimeMillis();
        System.out.println("Result is:");
        for (int i = 0; i < l + k; i++) {
            System.out.print(s[i]);
        }
        System.out.println();
        System.out.println("Time: " + (stop_s - start_s) / 1000.0 + " seconds");
        scanner.close();
    }
}