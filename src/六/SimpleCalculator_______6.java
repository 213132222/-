package 六;

import java.util.Scanner;

public class SimpleCalculator_______6 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入第一个数");
        double sum1= sc.nextDouble();
        System.out.println("请输入运算符");
        String operator=sc.next();
        System.out.println("请输入第二个数");
        double sum2 = sc.nextDouble();
        double sum=0;
        boolean isLegal=true;
        switch (operator){
            case "+":
                sum=sum1+sum2;break;
            case "-":
                sum=sum1-sum2;break;
            case "*":
                sum=sum1*sum2;break;
            case "/":
                if(sum2 ==0){
                System.out.println("除数不能为0");
                isLegal=false;
                break;
                }
            else{
                sum=sum1/sum2;
                break;
                }
            default:
                System.out.println("请输入正确的运算符");
                isLegal=false;

        }
        if(isLegal==true)System.out.println(sum);
    }
}
