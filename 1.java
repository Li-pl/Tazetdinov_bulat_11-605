import java.util.Scanner;
public class dz4_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                ===== Меню \"Java Brew\" =====
                1. Эспрессо .......... 150 руб.
                2. Американо ......... 170 руб.
                3. Капучино .......... 220 руб.
                4. Латте ............. 250 руб.
                5. Чай чёрный ........ 120 руб.
                ============================
                """);
        System.out.println("Выберите напиток: ");
        int number = scanner.nextInt();
        System.out.println("Введите количество");
        int kolvo = scanner.nextInt();
        int pricecoffee = 0;
        double price = 0;
        boolean f = false;
        String promocode = "JAVAFAN";
        String coffee = "";

        double skprice = 0;
        switch (number) {
            case 1:
                pricecoffee=150;
                if (kolvo < 10) {
                    price = kolvo * pricecoffee;
                } else {
                    System.out.println("Обратитесь к баристе");
                }
                coffee="Эспрессо";

                break;
            case (2):
                pricecoffee=170;
                if (kolvo < 10) {
                    price = kolvo * pricecoffee;
                } else {
                    System.out.println("Обратитесь к баристе");
                }coffee="Американо";
                break;
            case (3):
                pricecoffee=220;
                if (kolvo < 10) {
                    price = kolvo * pricecoffee;
                } else {
                    System.out.println("Обратитесь к баристе");
                }coffee="Капучино";
                break;
            case (4):
                pricecoffee=250;
                if (kolvo < 10) {
                    price = kolvo * pricecoffee;
                } else {
                    System.out.println("Обратитесь к баристе");
                }coffee="Латте";
                break;
            case (5):
                pricecoffee=120;
                if (kolvo < 10) {
                    price = kolvo * pricecoffee;
                } else {
                    System.out.println("Обратитесь к баристе");
                }coffee="Чай чёрный";
                break;
            default:
                System.out.println("Нет такого напитка");
        }

        System.out.println("Промокод? ");
        String promo = scanner.next();
        if (promo.toLowerCase().trim().equals(promocode.toLowerCase())) {
            skprice = price * 0.8;
            f = true;
        }
        System.out.println(skprice);
        System.out.println("Вставьте деньги");
        int money = scanner.nextInt();
        int change = money - (int) skprice;

        String promoLine;
        int itog;
        if (f) {
            promoLine = String.format("Промокод JAVAFAN ...... -%d руб.%n", (int) (price - skprice));
            itog = (int) skprice;
        } else {
            promoLine = "";
            itog = (int) price;
        }

        System.out.println(String.format("""
                ===== ЧЕК "Java Brew" =====
                %s x %d ............. %d руб.
                %s---------------------------
                Итого: ................ %d руб.
                Внесено: .............. %d руб.
                Сдача: ................ %d руб.
                ============================
                Спасибо за заказ! Ждём вас снова!""",
                coffee, kolvo, (int) price, promoLine, itog, money, change));
    }
}
