import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Введите целое число n: ");
    int n = scanner.nextInt();

    if (n < 0) {
        System.out.println("Ошибка: факториал отрицательного числа не определен");
    } else if (n > 12) { // 13! уже не помещается в int
        System.out.println("Слишком большое число");
    } else {
        int factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(factorial);
    }
    scanner.close();
}