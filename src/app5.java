import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Q1
        System.out.print("請輸入購物金額: ");
        int amount = scanner.nextInt();
        int coupon = (amount / 10000) * 1000;
        System.out.println("禮券金額為: " + coupon + "元");

        // Q2
        System.out.print("請輸入底: ");
        double base = scanner.nextDouble();
        System.out.print("請輸入高: ");
        double triHeight = scanner.nextDouble();
        double area = (base * triHeight) / 2;
        System.out.println("三角形面積為: " + area);

        // Q3
        System.out.print("請輸入體重(kg): ");
        double weight = scanner.nextDouble();
        System.out.print("請輸入身高(m): ");
        double userHeight = scanner.nextDouble();
        double bmi = weight / (userHeight * userHeight);
        System.out.printf("BMI 值為: %.2f\n", bmi); // 取小數點後兩位

        // Q4
        System.out.print("請輸入一個十進位整數: ");
        int number = scanner.nextInt();
        System.out.println("八進位表示法: " + Integer.toOctalString(number));
        System.out.println("十六進位表示法: " + Integer.toHexString(number).toUpperCase());
        
        scanner.close();
    }
}
