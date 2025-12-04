package 七;

import java.util.Scanner;

class BankAccount{

    private double balance;

    public BankAccount() {
    }

    public BankAccount(double balance) {
        if(balance<0){
            System.out.println("余额不能小于0,自动设余额为0");
            this.balance=0;
        }
        else
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            System.out.printf("成功存款%.2f元%n",amount);
            balance +=amount;
        }
        else{
            System.out.println("存款金额不能小于0");
        }
    }
    public void withdraw(double amount){
        if(amount>balance){
            System.out.println("取款失败，金额不足");
        }
        else if(amount<0){
            System.out.println("取款金额不能小于0");
        }
        else{
            System.out.printf("成功取款%.2f元%n",amount);
            balance-=amount;
        }
    }
    public void checkBalance(){
        System.out.printf("余额：%.2f元%n",balance);
    }
}
public class BankAccountManagement________7 {
    static void main(String[] args) {
        double amount=0;
        System.out.println("余额：10000元");
        BankAccount account=new BankAccount(10000);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println
                    ("存款按1" +
                            "取款按2" +
                            "查看余额按3"
                            +"退出按4");
            int num = sc.nextInt();
            switch (num) {
                case 1:
                    System.out.println("请输入存款金额");
                    amount = sc.nextDouble();
                    account.deposit(amount);
                    break;
                case 2:
                    System.out.println("请输入取款金额");
                    amount = sc.nextDouble();
                    account.withdraw(amount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    System.out.println("再见！");
                    return;
                default:
                    System.out.println("请输入正确的数字");
            }
        }
    }
}
