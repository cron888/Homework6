public class Main {

    public static void main(String[] args) {
        // Задача 1
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }
        // Задача 2
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        // Задача 3
        for (int i = 0; i <= 17; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        // Задача 4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        // Задача 5
        for (int year = 1904; year <= 2096; year++) {
            if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
                System.out.println(year + " год является високосным");
            }
        }
        // Задача 6: Вывод последовательности чисел: 7 14 21 28 35 42 49 56 63 70 77 84 91 98
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + " ");
        }
        System.out.println();



        // Задача 7: Вывод последовательности: 1 2 4 8 16 32 64 128 256 512
        for (int i = 1; i <= 512; i *= 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Задача 8
        int monthlyContribution = 29000;
        int total = 0;
        for (int month = 1; month <= 12; month++) {
            total += monthlyContribution;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }
        // Задача 9: Накопления в банке под 12% годовых (с учётом сложного процента)
        int monthlyContribution9 = 29000;
        double total9 = 0;
        double annualRate = 0.12;
        double monthlyRate = annualRate / 12; // 1% в месяц

        for (int month = 1; month <= 12; month++) {
            // Добавляем ежемесячный взнос
            total9 += monthlyContribution;
            // Начисляем проценты на текущую сумму (в конце месяца)
            total9 = total9 * (1 + monthlyRate);

            // Выводим сумму с округлением до целого числа
            System.out.println("Месяц " + month + ", сумма накоплений равна " + Math.round(total9) + " рублей");
        }
    }
}
