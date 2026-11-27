import java.util.Scanner;
public class dz2_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.print("Введите "+n+" чисел(ла) через пробел:");
        for (int i = 0; i<n; i++){
            arr[i]=scanner.nextInt();
        }

        System.out.print("Введите индекс для удаления:");
        int index = scanner.nextInt();

        int[] newArr = new int[n-1];
        int k = 0;

        for (int i = 0; i<n; i++){
            if (i == index){
                continue;
            }
            newArr[k] = arr[i];
            k++;
        }

        System.out.print("Новый массив:");
        for (int i = 0; i<n-1; i++){
            System.out.print(newArr[i]+" ");
        }
    }
}
