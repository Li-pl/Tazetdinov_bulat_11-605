import java.util.Scanner;

public class dz2_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Введите " + n + " чисел через пробел: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int half = n / 2;
        for (int i = 0; i < half; i++) {
            int temp = arr[i];
            arr[i] = arr[i + half];
            arr[i + half] = temp;
        }
        System.out.print("Результат: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
