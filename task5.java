import java.util.Scanner;
import java.util.Random;

public class task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = scanner.nextInt();

        System.out.println("1 - перевірити на зростання");
        System.out.println("2 - перевірити на спадання");
        System.out.print("Ваш вибір: ");
        int mode = scanner.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(101);
        }

        System.out.print("Масив: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        boolean ok = true;

        if (mode == 1) {
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) ok = false;
            }
        } else {
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] < arr[i + 1]) ok = false;
            }
        }

        if (ok) System.out.println("Так");
        else System.out.println("Ні");
    }
}
