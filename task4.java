public class task4 {
    public static void main(String[] args) {
        int count = 0;
        System.out.println("Таблиця синусів від 0 до 90:");

        for (int i = 0; i <= 90; i++) {
            double s = Math.sin(Math.toRadians(i));
            System.out.printf("%.5f ", s);
            count++;
            if (count == 10) {
                System.out.println();
                count = 0;
            }
        }
    }
}
