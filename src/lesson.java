import java.util.Scanner;

public class lesson {
    public static void main(String[] args) {
        
        System.out.print("請輸入目前所剩油量（單位：公升）：");
        
        Scanner sc = new Scanner(System.in); 
        int liter = sc.nextInt();  
        
        // 判斷油量是否小於2公升
        // 如果小於2公升，印出"油量已經不足，該加油了！"
        if (liter<2)
            System.out.println("油量已經不足，該加油了！");
        else if (liter<5)
            System.out.println("要注意囉");
        else
            System.out.println("祝您行車愉快。");

        /*
        可以使用大括弧將多行程式碼包起來
        if (條件) {
            // 執行語句1
            // 執行語句2
        }
        */

        //------藥費計算------
        Scanner keyin = new Scanner(System.in);
        System.out.print("輸入藥費(>0):");
        int drug_money = keyin.nextInt();
        
        // TODO: 計算藥品部分負擔費用
        System.out.println("無法負擔費用");
        // 公式：(藥費-1) / 100 * 20
        // 上限為200元
        int drugselfpay=(drug_money-1)/100 *20;
        if (drugselfpay<200)
            System.out.print("藥品部分負擔費用:" + drugselfpay + "元");
        else
            System.out.print("藥品部分負擔費用:200元");

/* 
        //------統一發票對獎------
        int topPrize, num;
            System.out.print("輸入本期開獎的統一發票頭獎號碼(8碼):");
        topPrize = keyin.nextInt();    
            System.out.print("輸入手中的統一發票號碼(8碼):");
        num = keyin.nextInt();
        
        // TODO: 判斷末3碼是否相同
        // 提示：使用 % 1000 可以取得末3碼
        
*/     
        
        keyin.close();

        //----------依考績決定動作: Switch case---------------------
        
        System.out.print("請輸入年度考績（優、甲、乙、丙）：");
        String grade = sc.next();
        
        // TODO: 使用 switch case 判斷考績等級
        // 優：10000元
        // 甲：8000元  
        // 乙：6000元
        // 丙：4000元
        // 其他：沒有獎金
        switch(grade){
            case "優":
                System.out.println("獎金10000元");
                break;
            case "甲":
                System.out.println("獎金8000元");
                break;
            case "乙":
                System.out.println("獎6000元");
                break;
            case "丙":
                System.out.println("獎金4000元");
                break;
            default:
                System.out.println("你死定了!");
                break;
        }

        // HW! 11/27
        //------小試身手------
        // 請用條件判斷寫一支程式，讓用戶連續輸入三個數字，判斷是否可為三角形的三邊長
        // 提示：三角形成立條件 - 任意兩邊和必須大於第三邊
        // 若不行 
        System.out.print("請輸入第一個邊長：");
        // TODO: 完成輸入與判斷
        
        
    }
}