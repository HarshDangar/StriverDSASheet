package BasicMaths;

public class GCD_LCM {
    public static void main(String[] args) {
        System.out.println(gcd(20, 30));
        System.out.println(lcm(20, 30));
    }

    private static int gcd(int a, int b) {
        if (b == 0)
            return a;

        return gcd(b, a % b);
    }

    private static int lcm(int a, int b) {
        return (int) (a * b) / gcd(a, b);
    }
}
