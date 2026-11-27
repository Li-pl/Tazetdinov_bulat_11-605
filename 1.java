public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      int var1 = Integer.parseInt(var0[0]);
      int var2 = var1 / 100;
      int var3 = var1 % 100;
      System.out.println("Ваша сдача " + var2 + " руб. " + var3 + " коп.");
   }
}
