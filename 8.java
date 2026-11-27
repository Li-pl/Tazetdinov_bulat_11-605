import java.util.Scanner;
class Result{
    int n ;
    int[] arr;
    void result(){
        int f=arr[n-1];
        for (int i =n-1;i>0;i--) {
            arr[i]=arr[i-1];

        }
        arr[0]=f;
        for (int i =0;i<n;i++){
            System.out.println(arr[i]);
        }

    }
}
public class dz2_8 {
    public static void main(String[] args) {
        int c=0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        System.out.print("Введите "+size+"  чисел(ла) через пробел:");
        for (int i =0; i<size;i++){
            arr[i]=scanner.nextInt();
        }
        Result myResult = new Result();
        myResult.n=size;
        myResult.arr=arr;
        myResult.result();
    }
}
