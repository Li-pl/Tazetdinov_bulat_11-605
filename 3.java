import java.util.Scanner;
public class dz2_3 {
    public static void main(String[] args) {
        int c=0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива:");
        int n = scanner.nextInt();
        System.out.print("Введите элемент, который требуется найти: ");
        int e = scanner.nextInt();

        int[] arr = new int[n];
        System.out.print("Введите "+n+"  чисел через пробел:");
        for (int i =0; i<n;i++){
            arr[i]=scanner.nextInt();
        }
        
        for( int i=0; i<n;i++){
            if(arr[i]==e) {
                c = c + 1;
            }
        }
        if (c>=1){
            System.out.print("true");

        }else {
            System.out.print("false");
        }
    }
}
