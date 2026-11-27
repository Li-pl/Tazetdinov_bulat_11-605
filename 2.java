import java.util.Scanner;
public class dz2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Введите "+n+"  чисел через пробел:");
        for (int i =0; i<n;i++){
            arr[i]=scanner.nextInt();
        }
        int minArr=-100;
        for( int i=1; i<n;i++){
            if(arr[i]<=minArr){
                minArr=arr[i];
            }
        }
        System.out.print("Минимальное число: "+minArr);


    }
}
