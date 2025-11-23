import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість кутів: ");
        int n = scanner.nextInt();
        double[] arr = new double[n];

        double sum = 0;

        System.out.println("Введіть кути:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextDouble();
            sum += arr[i];
        }

        double need = 180 * (n - 2);

        if (sum == need) System.out.println("Може існувати");
        else System.out.println("Не може існувати");
    }
}
