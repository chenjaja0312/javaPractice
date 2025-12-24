public class App {
    public static void main(String[] args) throws Exception {
        //byte,short,int,;ong,float,double,char,boolen,String
      
        //整數
        byte b=10;
        short s=300;
        int i=1000;
        long l=3000000L;
        //小數
        float f=3.14159f;
        double d=3.141598776;
        //字元 用單引號
        char h ='H';

        boolean flag=true;
        //字串 用雙引號
        String name="你好";

        System.out.println("byte:"+b);
        System.out.println("short:"+s);
        System.out.println("int:"+i);
        System.out.println("long:"+l);
        System.out.println("Hello, World!");
        System.out.printf("%.2f",f);
        System.out.printf("%.3f",d);
        System.out.println("char:"+h);
        System.out.println("boolean:"+flag);
        System.out.println("String:"+name);
    }
}
