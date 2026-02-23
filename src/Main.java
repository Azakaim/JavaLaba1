import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Установка кодировки UTF-8 для корректного отображения русских символов
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

        while (true) { 
            System.out.println("Часть 1:");
            System.out.println("  1. Принадлежность точки области");
            System.out.println("  2. Вычисление выражения (float/double/BigDecimal)");
            System.out.println("Часть 2:");
            System.out.println("  3. Сумма чётных элементов");
            System.out.println("  4. Кол-во элементов кратных K1 и не кратных K2");
            System.out.println("  5. S = 1+3+5+7+...");
            System.out.println("  0. Выход");
            System.out.print("Выберите задачу: ");

            int choice = readInt();
            switch (choice) {
                case 1: task1_1(); break;
                case 2: task1_2(); break;
                case 3: task2_2(); break;
                case 4: task2_33(); break;
                case 5: task2_36(); break;
                case 0:
                    System.out.println("Выход.");
                    return;
                default:
                    System.out.println("Некорректный выбор, повторите.");
            }
        }
    }

    // =====================================================================
    // Часть 1, Задача 1: принадлежность точки заштрихованной области
    // Область (3-я четверть): -7 <= x <= 0, y <= 0
    // =====================================================================
    public static void task1_1() {
        System.out.println("\n--- Часть 1, Задача 1 ---");
        System.out.println("Область (3-я четверть): -7 <= x <= 0,  y <= 0");
        System.out.print("Введите X: ");
        double x = readDouble();
        System.out.print("Введите Y: ");
        double y = readDouble();

        boolean result = belongsToArea(x, y);
        System.out.println("Точка (" + x + ", " + y + ") "
                + (result ? "ПРИНАДЛЕЖИТ" : "НЕ ПРИНАДЛЕЖИТ") + " области.");
        System.out.println("Результат: " + result);
    }

    public static boolean belongsToArea(double x, double y) {
        return x >= -7 && x <= 0 && y <= 0;
    }

    // =====================================================================
    // Часть 1, Задача 2: ((a+b)^2 - (a^2 + 2ab)) / b^2
    // a = 1000, b = 0.0001.  Математически = b^2 / b^2 = 1
    // =====================================================================
    public static void task1_2() {
        System.out.println("\n--- Часть 1, Задача 2 ---");
        System.out.println("Выражение: ((a+b)^2 - (a^2 + 2ab)) / b^2");
        System.out.println("a = 1000, b = 0.0001\n");

        // float
        float af = 1000f;
        float bf = 0.0001f;
        float numF = (af + bf) * (af + bf) - (af * af + 2 * af * bf);
        float resF = numF / (bf * bf);
        System.out.println("float:      " + resF);

        // double
        double ad = 1000.0;
        double bd = 0.0001;
        double numD = (ad + bd) * (ad + bd) - (ad * ad + 2 * ad * bd);
        double resD = numD / (bd * bd);
        System.out.println("double:     " + resD);

        // BigDecimal
        BigDecimal aBD = new BigDecimal("1000");
        BigDecimal bBD = new BigDecimal("0.0001");
        BigDecimal sum = aBD.add(bBD);
        BigDecimal numBD = sum.multiply(sum)
                .subtract(aBD.multiply(aBD)
                        .add(new BigDecimal("2").multiply(aBD).multiply(bBD)));
        BigDecimal denBD = bBD.multiply(bBD);
        BigDecimal resBD = numBD.divide(denBD, MathContext.DECIMAL128);
        System.out.println("BigDecimal: " + resBD);

        System.out.println("\nКомментарий:");
        System.out.println("Математически выражение упрощается до b^2/b^2 = 1.");
        System.out.println("BigDecimal даёт точный результат 1.");
        System.out.println("float и double могут давать погрешность из-за");
        System.out.println("ограниченной точности представления вещественных чисел.");
    }

    // =====================================================================
    // Часть 2, Задача 2: сумма чётных элементов последовательности из n чисел
    // Цикл: for
    // =====================================================================
    public static void task2_2() {
        System.out.println("\n--- Часть 2, Задача 2: сумма чётных элементов ---");
        System.out.print("Введите n (кол-во элементов): ");
        int n = readPositiveInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Элемент [" + i + "]: ");
            int elem = readInt();
            if (elem % 2 == 0) {
                sum += elem;
            }
        }
        System.out.println("Сумма чётных элементов: " + sum);
    }

    // =====================================================================
    // Часть 2, Задача 33: кол-во элементов кратных K1 и не кратных K2
    // Последовательность завершается нулём.
    // Цикл: while
    // =====================================================================
    public static void task2_33() {
        System.out.println("\n--- Часть 2, Задача 4 ---");
        System.out.println("Кол-во элементов, кратных K1 и не кратных K2.");
        System.out.println("Последовательность завершается нулём.\n");

        System.out.print("Введите K1 (не 0): ");
        int k1 = readNonZeroInt();
        System.out.print("Введите K2 (не 0): ");
        int k2 = readNonZeroInt();

        int count = 0;
        System.out.print("Элемент: ");
        int elem = readInt();

        while (elem != 0) {
            if (elem % k1 == 0 && elem % k2 != 0) {
                count++;
            }
            System.out.print("Элемент: ");
            elem = readInt();
        }
        System.out.println("Количество подходящих элементов: " + count);
    }

    // =====================================================================
    // Часть 2, Задача 36: S = 1 + 3 + 5 + 7 + ... (n слагаемых)
    // Цикл: do-while
    // =====================================================================
    public static void task2_36() {
        System.out.println("\n--- Часть 2, Задача 5: S = 1+3+5+7+... ---");
        System.out.print("Введите n (кол-во слагаемых): ");
        int n = readPositiveInt();

        int sum = 0;
        int term = 1;
        int i = 0;
        do {
            sum += term;
            term += 2;
            i++;
        } while (i < n);

        System.out.println("S = " + sum);
    }

    // ========================  Валидация ввода  ==========================

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка: введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Ошибка: введите число: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    private static int readPositiveInt() {
        int val = readInt();
        while (val <= 0) {
            System.out.print("Число должно быть > 0: ");
            val = readInt();
        }
        return val;
    }

    private static int readNonZeroInt() {
        int val = readInt();
        while (val == 0) {
            System.out.print("Число не должно быть 0: ");
            val = readInt();
        }
        return val;
    }
}
