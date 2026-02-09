import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        String buildingType = sc.nextLine().trim();
        double amountInsured = sc.nextDouble();
        int claims = sc.nextInt();

        double rate = 0;
        double processingCharge = 0;
        double discountPercent = 0;


        if (buildingType.equalsIgnoreCase("Domestic")) {

            if (amountInsured < 100000) {
                rate = 0.003;
            } else {
                rate = 0.0025;
            }

            processingCharge = 50;

            if (claims == 0) {
                discountPercent = 0.10;
            }

        }

        else if (buildingType.equalsIgnoreCase("Commercial")) {

            if (amountInsured < 250000) {
                rate = 0.005;
            } else {
                rate = 0.0075;
            }

            processingCharge = 80;

            if (claims == 0) {
                discountPercent = 0.15;
            }

        }


        double premium = (amountInsured * rate) + processingCharge;


        premium = premium - (premium * discountPercent);


        System.out.printf("%.2f", premium);

        sc.close();
    }
}

