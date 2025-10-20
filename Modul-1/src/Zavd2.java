import java.util.Scanner;

public class Zavd2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість рядків: ");
        int rows = scanner.nextInt();
        System.out.print("Введіть кількість стовпців: ");
        int cols = scanner.nextInt();

        // Створення двовимірного масиву
        int[][] array = new int[rows][cols];

        // Заповнення
        System.out.println("Введіть елементи масиву:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = scanner.nextInt();
            }
        }

        // Знаход суму дод елементів 
        for (int i = 0; i < rows; i++) {
            int sum = 0;
            for (int j = 0; j < cols; j++) {
                if (array[i][j] > 0) {
                    sum += array[i][j];
                }
            }
            System.out.println("Сума додатніх елементів рядка " + (i + 1) + " = " + sum);
        }

        scanner.close();
    }
}
