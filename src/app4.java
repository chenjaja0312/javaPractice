import java.util.Scanner; // 1. 必須匯入 Scanner 才能使用

public class App {
    public static void main(String[] args) throws Exception {
        
        // --- 第一部分 ---
        int a;
        a = 20;
        int b = 555;

        boolean test = false;
        char ch = '\n';

        int c, d, e, f, sum;
        c = 1;
        d = 2;
        e = 3;
        f = 4;
        sum = c + d + e + f;

        // --- 第二部分 (修正：變數名稱重複) ---
        // 原本是 int a,b,c,d; 這裡改名為 a2, b2... 以避免與上面衝突
        int a2, b2, c2, d2; 
        a2 = b2 = c2 = d2 = 5 + 8; // 全部等於 13
        
        // --- 第三部分 (修正：變數名稱重複) ---
        // 原本是 int a=3; 改名為 a3
        int a3 = 3;
        // 原本是 float b=2/3f; 改名為 b3
        float b3 = 2 / 3f;  
    
        // --- 第四部分：自增運算 (修正：變數重複) ---
        int i = 5;
        int j = 5;
        i++; // i 變為 6
        
        // --- 第五部分：複雜運算 (修正：變數重複) ---
        // 原本又宣告了一次 int i=5; 這裡改名為 i2, j2
        int i2 = 5;
        int j2;
        
        // 運算邏輯：(i2++)先取值5，然後i2變6。之後 + i2 (此時是6) + 5
        // j2 = 5 + 6 + 5 = 16
        j2 = (i2++) + i2 + 5; 

        /* (i<j)&&(i!=j) -> And
        || -> Or
        ^ -> Xor
        ! -> not
        >> ->右移位元
        */
        
        // --- 第六部分：Scanner 輸入 ---
        int age;
        Scanner sc = new Scanner(System.in); // 建立掃描器
        
        System.out.println("請輸入你的年齡:");
        age = sc.nextInt();
        System.out.println("你的年齡為:" + (age - 5));

        int count;
       
        
        System.out.println("請輸入蘋果數量:");
        count = sc.nextInt(); // 使用 sc
        System.out.println("每人可以分得蘋果為:" + count / 7);
        System.out.println("剩下的蘋果數為:" + count % 7);

        // --- 輸出結果 ---
        // 這裡印出的 a 是最上面定義的 20
        System.out.println("int is:" + a);
        // 這裡原本印 b，現在印上面的 b3 (浮點數測試) 或是原本的 b，假設你是要測浮點數
        System.out.println("Your float input is:" + b3);
        
        String st1 = "An apple a day";
        System.out.println("st1的長度是:\t" + st1.length());
        System.out.println("  * \n *** \n*****");
        System.out.println("the sum is:" + sum);
        
        // 印出第二部分的變數
        System.out.println("a2,b2,c2,d2 分別是" + a2 + "\t" + b2 + "\t" + c2 + "\t" + d2 + "\t");
        System.out.println("2/3=" + b3);
        
        // 測試 i 和 j (第一組)
        System.out.println("i++:" + i++);  // 先印出目前的 i (6)，再加 1 -> i變7
        System.out.println("++j:" + ++j);  // 先加 1 -> j變6，再印出
        
        // 測試 i2 和 j2 (第二組，原本算式 j=16 的那組)
        System.out.println("final i2 and j2 :" + i2 + "\t" + j2); // 修正字串拼接 "t" 為 "\t"
        System.out.println("j2:" + j2);
        System.out.println("i2!=j2:" + (i2 != j2)); 
        
        // 記得關閉 Scanner (良好的習慣)
        sc.close();
    }
}

/* 
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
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
/* 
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

*/