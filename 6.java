import java.util.Scanner;
public class dz2_6 {
    public static void main(String[] args) {
        int c=0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int n = scanner.nextInt();

        int sum=0;

        int[] arr = new int[n];
        System.out.print("Введите "+n+"  чисел(ла) через пробел:");
        for (int i =0; i<n;i++){
            arr[i]=scanner.nextInt();
        }
        for (int i=0;i<n;i++){
            if (arr[i]%2==0){
                sum=sum+arr[i];

            }


        }
        System.out.print(sum);
    }
}
