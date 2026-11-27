import java.util.Scanner;
public class dz3_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите расстояние: ");
        int distance = Integer.parseInt(args[0]);
        System.out.print("Наличие vip подписки: ");
        boolean isVip = Boolean.parseBoolean(args[1]);
        double res;
        if (isVip){
            if (distance>5){
                res=(distance*50-(distance/3*50))*0.8;
            }else{
                res=(distance*50-(distance/3*50));}

        }else{
            res=(distance*50-(distance/3*50));
        }
        System.out.println(res);


    }
}
