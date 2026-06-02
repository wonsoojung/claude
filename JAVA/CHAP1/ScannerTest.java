import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("이름을 입력하세요: ");
        String name = sc.nextLine();
        System.out.println("입력한 이름: " + name);
        System.out.print("나이를 입력하세요: ");
        int age = sc.nextInt();
        System.out.println("입력한 나이: " + age);
        sc.close();
    }
}
