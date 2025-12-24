public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}

public class App{
    public static void main(String[] args) throws Exception{
    // byte,short,int,long,float,double,char,boolean,String
        int age =25;

        byte b=10;
        short s;
        s=300;
        int i=1000;
        long l=100000L;

        float f=3.14f;
        double d=3.14159;

        char c='A';
        boolean flag=true;
        String name="你好";

        System.out.println("===變數值 與 所估大小 ===");
        System.out.println("年齡:" +age +"| 所估大小:"+Integer.BYTES);
        System.out.println("INT數值範圍:"+Integer.MIN_VALUE+"~"+Integer.MAX_VALUE);

        System.out.println("byte:"+b);
        System.out.println("short:"+s);
        System.out.println("int:" +i);
        System.out.println("long:"+l);
        System.out.println("float:"+f);
        System.out.println("double:"+d);
        System.out.println("char:"+c);
        System.out.println("boolean:"+ flag);
        System.out.println("String:"+name);
    }
}


