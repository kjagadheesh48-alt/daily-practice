
class Solution2 {

    static void armstrongNumber(int n) {

        int m = n;
        int sum = 0;
        int len = 0;

        for(int i = 1; n > 0; i++) {
            len = i;
            n = n / 10;
        }

        n = m;

        int amm = 0;
        int am = 1;

        while(n > 0) {

            sum = n % 10;

            am = 1;  // Mistake 2 fixed

            for(int j = 0; len > j; j++) {
                am = am * sum;  // Mistake 1 fixed
            }

            amm = am + amm;

            n = n / 10;
        }

        System.out.println(amm); // Mistake 4 fixed

    }

    public static void main(String[] args) {
        int n = 123;
        armstrongNumber(n); // Mistake 3 fixed
    }
}
