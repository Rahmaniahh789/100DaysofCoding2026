
import java.util.Scanner;

public class Day91{
    static int tambah(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();

        int hasil = tambah(a, b);
        System.out.println("Hasil: " + hasil);

        input.close();
    }
}
