import java.util.Scanner;
public class dz2_4 {
    public static void main(String[] args) {
        int c=0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int n = scanner.nextInt();
        System.out.print("Введите элемент, индекс  которого требуется найти: ");
        int e = scanner.nextInt();
        int index=-1;

        int[] arr = new int[n];
        System.out.print("Введите "+n+"  чисел(ла) через пробел:");
        for (int i =0; i<n;i++){
            arr[i]=scanner.nextInt();
        }
        for (int i=0;i<n;i++){
            if (arr[i]==e){
                index=i;
            }


        }
        System.out.print(index);
    }
}
