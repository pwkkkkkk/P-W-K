import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 初始余额 1000
        double balance = 1000.0;
        int choice;

        // 循环显示菜单，直到选择 0 退出
        do {
            System.out.println("\n===== ATM 菜单 =====");
            System.out.println("1. 查询余额");
            System.out.println("2. 取款");
            System.out.println("3. 存款");
            System.out.println("0. 退出");
            System.out.print("请选择操作：");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // 查询余额
                    System.out.printf("当前余额：%.1f\n", balance);
                    break;

                case 2:
                    // 取款
                    System.out.print("请输入取款金额：");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("错误：金额必须为正数！");
                    } else if (withdraw % 100 != 0) {
                        System.out.println("错误：金额必须是100的整数倍！");
                    } else if (withdraw > balance) {
                        System.out.printf("错误：余额不足，可用余额：%.1f\n", balance);
                    } else {
                        balance -= withdraw;
                        System.out.println("取款成功！");
                        System.out.printf("当前余额：%.1f\n", balance);
                    }
                    break;

                case 3:
                    // 存款
                    System.out.print("请输入存款金额：");
                    double deposit = sc.nextDouble();

                    if (deposit <= 0) {
                        System.out.println("错误：存款金额必须为正数！");
                    } else {
                        balance += deposit;
                        System.out.println("存款成功！");
                        System.out.printf("当前余额：%.1f\n", balance);
                    }
                    break;

                case 0:
                    System.out.println("已退出ATM，感谢使用！");
                    break;

                default:
                    System.out.println("输入无效，请重新选择！");
            }

        } while (choice != 0);

        sc.close();
    }
}