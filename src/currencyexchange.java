import java.util.Scanner;

public class currencyexchange {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        double usd;
        int rate = 26200;

        System.out.print("Enter USD need exchange : ");
        usd = scanner.nextDouble();

        System.out.print(usd + " USD  = " + usd * rate + " VND " );

    }
}
