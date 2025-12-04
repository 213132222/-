package 三;

import java.util.Scanner;

public class CircleArea______3 {
    public static void main(String[] args) {
        final double PI=Math.PI;
        Scanner sc=new Scanner(System.in);
        double radius=sc.nextDouble();
        System.out.printf("%.2f",PI*radius*radius);
    }
}
