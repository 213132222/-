package 五;

import java.util.Scanner;

public class LeapYearJudge________5 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        boolean isLeapYear=(year%400==0)||(year%4==0&&year%100!=0);
        if(isLeapYear){
            System.out.println("yes");
        }
        else System.out.println("no");
    }
}
