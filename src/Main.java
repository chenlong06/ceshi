import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("请输入第一个数：");
    double num1 = scanner.nextDouble();

    System.out.println("请输入第二个数：");
    double num2 = scanner.nextDouble();

    double result = add(num1, num2);
    System.out.println(String.format("%.2f + %.2f = %.2f", num1, num2, result));

    scanner.close();
    System.out.println("");
    System.out.println("ceshi");
}

/**
 * 计算两个数的和
 * @param a 第一个数
 * @param b 第二个数
 * @return 两数之和
 */
double add(double a, double b) {
    return a + b;
}
