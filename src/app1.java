public class App {
    public static void main(String[] args) throws Exception{
        
        int a;
        a=20;
        int b=555;

        boolean test=false;
        char ch='\n';

        int c,d,e,f,sum;
        c=1;
        d=2;
        e=3;
        f=4;
        sum=c+d+e+f;
        int a,b,c,d;
        a=b=c=d=5+8;
        
        int a=3;
        float b=2/3f;  // long 數字後面要加l、float 加f
    
   // var++   ++var
        int i=5;
        int j=5;
        i++; //i=i+1
        
        int i=5;
        int j;
        j=(i++)+i+5; //j=16
   /* 
    (i<j)&&(i!=j) -> And
    || -> Or
    ^ -> Xor
    //! -> not

    >> ->右移位元
    
    */
        
    //! --> not

    // 使用者輸入的資料
        int age;
        Scanner sc=new Scanner(System.in);
        
        System.out.println("請輸入你的年齡:");
        age=sc.nextInt();
        System.out.println("你的年齡為:"+(age-5));

        int count;
        Scanner a=new Scanner(System.in);
        System.out.println("請輸入蘋果數量:");
        count=sc.nextInt();
        System.out.println("每人可以分得蘋果為:"+count/7);
        System.out.println("剩下的蘋果數為:"+count%7);


        System.out.println("int is:"+a);
        System.out.println("Your input is:" +b);
        String st1="An apple a day";
        System.out.println("st1的長度是:\t" + st1.length());
        System.out.println("  * \n *** \n*****");
        System.out.println("the sum is:"+sum);
        System.out.println("a,b,c,d 分別是"+ a+"\t"+b+"\t"+c+"\t"+d+"\t");
        System.out.println("2/3=" +b);
        System.out.println("i++:"+i++);  //++在後面:先print5 再加上1
        System.out.println("++j:"+ ++j); //++在前面:先加上1 再print
        System.out.println("final i and j :" +i+"t"+j);
        System.out.println("j:"+j);
        System.out.println("i==j:"+(i!=j));  //5不等於16 -> True
        
    }
}

