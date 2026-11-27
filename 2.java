import java.util.Scanner;
public class dz3_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество напитков: ");
        int colvo = Integer.parseInt(args[0]);
        System.out.println("Введите название напитка: ");
        String drink = args[1];
        int milk=500;
        int water=1000;
        int c=0;
        if (drink.equals("americano")){
            for (int i =1;i<=colvo;i++){
                if ((water-200)>=0){
                    water-=200;
                    c+=1;
                }}
            if (c==colvo){
                System.out.println("Получилось сделать все "+colvo+" чашек");
                System.out.println("Остаток воды: "+ water +" остаток молока: "+ milk);
            }else{
                System.out.println("Получилось сделать только "+c+" чашек");
                System.out.println("Остаток воды: "+ water +" остаток молока: "+ milk);}

        }else if ((drink.equals("latte"))) {
            if (colvo <= 4) {
                water = water - colvo * 100;
                milk = milk - colvo * 100;
                System.out.println("Получилось сделать все " + colvo + " чашек");
                System.out.println("Остаток воды " + water + " остаток молока " + milk);
            } else {
                System.out.println("Получилось сделать 4 чашки");
                System.out.println("Капучинатор засорился");
                System.out.println("Остаток воды " + (water - 400) + " остаток молока " + (milk - 400));}
        }else{
            System.out.print("Нет такого напитка");
        }
    }
}
