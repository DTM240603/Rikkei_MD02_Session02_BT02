import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int month;
        do {
            System.out.println("Nhập tháng: ");
            month = sc.nextInt();

            if (month < 1 || month > 12){
                System.err.println("Tháng không hợp lệ.");
            }
        } while (month < 1 || month > 12);

        switch (month){
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.printf("Tháng %d có 31 ngày.", month);
                break;

            case 4, 6, 9, 11:
                System.out.printf("Tháng %d có 30 ngày.", month);
                break;

            case 2:
                System.out.printf("Tháng %d có 28 hoặc 29 ngày.", month);
                break;
        }
    }
}