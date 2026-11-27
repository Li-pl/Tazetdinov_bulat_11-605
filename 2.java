import java.util.Scanner;

public class dz4_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word3 = scanner.nextLine();
        String word = word3.repeat(1000000);
        int ln=word.length();
        char[] word2 = new char[ln];

        for (int i=0;i<ln;i++){
            char b=word.charAt(i);
            if ((i+1)%5==0){
                word2[i]='&';
            }else{
                word2[i]=b;
            }
        }
        String res=String.valueOf(word2);
        System.out.print(res);

    }
}
