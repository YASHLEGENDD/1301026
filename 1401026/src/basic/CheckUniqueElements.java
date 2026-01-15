package basic;

import java.util.HashSet;
import java.util.Scanner;

class CheckUniqueElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        HashSet<Integer> set = new HashSet<>();
        boolean unique = true;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (set.contains(arr[i])) {
                unique = false;
                break;
            }
            set.add(arr[i]);
        }

        if (unique) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}
