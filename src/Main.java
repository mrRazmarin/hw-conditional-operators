import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int counter = 0;
        int tempDaysInYear;
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("Введите год: ");
            int inputYear = Integer.parseInt(scanner.nextLine());

            System.out.println("Введите количество дней:");
            int inputDays = Integer.parseInt(scanner.nextLine());
            tempDaysInYear = LeapYear.checkLeapYear(inputYear);
            if (tempDaysInYear == inputDays) {
                counter++;
            }
            else break;
        }
        System.out.println("Неправильно! В этом году " + tempDaysInYear + " дней!");
        System.out.println("Набрано очков: " + counter);
    }
}
