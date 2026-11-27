public class Main3{
	public static void main(String[] args){
        

		int a = Integer.parseInt(args[0]);
        int b =  Integer.parseInt(args[1]);
        System.out.println("Изначально а  = "+a+" b = "+b );
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("После наших изменений а = "+a+"  b = "+b);

	}
}
