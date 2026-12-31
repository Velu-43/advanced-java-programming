class ArmstrongNumbers {
    public static void main(String[] args) {

        int count = 0;

        for (int n = 1; n <= 10000; n++) {

            int temp = n;
            int digits = 0;

            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            temp = n;
            int sum = 0;

            while (temp > 0) {

                int rem = temp % 10;
                int power = 1;

                for (int i = 1; i <= digits; i++) {
                    power *= rem;
                }

                sum += power;
                temp /= 10;
            }

            if (sum != n)
                continue;

            System.out.println(n);
            count++;

            if (count == 10)
                break;
        }
    }
}