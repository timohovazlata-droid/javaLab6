import java.util.Scanner;
import java.util.Random;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(101);
        }

        System.out.print("Масив: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.print("Введіть значення, яке потрібно знайти: ");
        int oldValue = scanner.nextInt();

        System.out.print("Введіть нове значення: ");
        int newValue = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] == oldValue) arr[i] = newValue;
        }

        System.out.println("Результат:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
