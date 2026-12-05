import java.util.Scanner;

class Box{
    String name;
    String otpv;
    String polkych1;
    String contents;
    double weight;


    Box(String.name, String.otpv, String.polkych1, String.contents, double.weight){
        this.name = name;
        this.otpv = otpv;
        this.polkych1 = polkych1;
        this.contents = contents;
        this.weight = weight;
    }

    void setName(String n){
        name = n;// здесь мы можем поменять имя
    }

    void setotpv(String f){
        otpv = f // здесь меняем отправителя
    }

    void setpolkych1(String t){
        polkych1 = t;// здесь получателя
    }

    void setContents(String c){
        contents = c;// здес
    }

    void setWeight(double w){
        weight = w; // меняем вес 
    }

    void showIn(){
        System.out.println("Информация о текущей коробке: ");
        System.out.println("Название коробки " + name);
        System.out.println("От кого: " + otpv);
        System.out.println("Кому: " + polkych1);
        System.out.println("Содержание: " + contents);
        System.out.println("Вес: %.2f " + weight);
    }
}

class Robot {
    private Box box;

    void receive(Box b) {
        box = b;
        System.out.println("Робот взял коробку.");
    }

    boolean hBox(){
        return box != null;
    }


}
