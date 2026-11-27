import java.util.Scanner;
class Res{
    int n ;
    int[] arr;
    void result(){
        int[] narr=new int[n];
        for (int i =0;i<n;i++){
            narr[i]=arr[i];
        }
        for (int i =0;i<n;i++){
            System.out.println(narr[i]);
        }
    }
}
public class dz2_7 {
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
        Res myResult = new Res();
        myResult.n=size;
        myResult.arr=arr;

        myResult.result();
    }
}
