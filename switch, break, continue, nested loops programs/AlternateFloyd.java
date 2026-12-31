class AlternateFloyd {
    public static void main(String[] args) {

        int num = 1;

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {

                if (i % 2 == 0 || num % 2 == 0) {
                    num++;
                    continue;
                }

                System.out.print(num + " ");
                num++;
            }

            System.out.println();
        }
    }
}