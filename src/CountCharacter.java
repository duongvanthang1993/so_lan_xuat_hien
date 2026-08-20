import java.util.Scanner;

public class CountCharacter {
    public static void main(String[] args) {
        String str = " chao mung ban den voi lap trinh java";

        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap vao mot ky tu can dem: ");
        char ch = scanner.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ch) {
                count++;

            }
        }
        System.out.println(" so lan xuat hien cua ky tu" + ch + "trong chuoi la: " + count);
        scanner.close();
    }
}
