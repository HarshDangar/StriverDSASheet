package BasicMaths;

import java.util.ArrayList;
import java.util.List;

public class AllDivisors {
    public static void main(String[] args) {
        System.out.println(divisors(36));
    }

    private static List<Integer> divisors(int n) {
        List<Integer> result = new ArrayList<>();

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                result.add(i);

                if (i != n / i) {
                    result.add(n / i);
                }
            }
        }
        return result;
    }
}
