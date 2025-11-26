import java.util.Scanner;

public class sales2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Bill To ---
        System.out.println("Enter BILL TO Name:");
        String billToName = input.nextLine();
        System.out.println("Enter BILL TO Address (single line):");
        String billToAddress = input.nextLine();
        System.out.println("Enter BILL TO GSTIN:");
        String billToGstin = input.nextLine();
        System.out.println("Enter BILL TO Contact:");
        String billToContact = input.nextLine();
        System.out.println("Enter BILL TO Email:");
        String billToEmail = input.nextLine();

        // --- Ship To ---
        System.out.println("\nEnter SHIP TO Name:");
        String shipToName = input.nextLine();
        System.out.println("Enter SHIP TO Address (single line):");
        String shipToAddress = input.nextLine();
        System.out.println("Enter SHIP TO GSTIN:");
        String shipToGstin = input.nextLine();
        System.out.println("Enter SHIP TO Contact:");
        String shipToContact = input.nextLine();
        System.out.println("Enter SHIP TO Email:");
        String shipToEmail = input.nextLine();

        // --- Product 1 ---
        System.out.println("\nEnter Product 1 Code:");
        String code1 = input.nextLine();
        System.out.println("Enter Product 1 Name:");
        String name1 = input.nextLine();
        System.out.println("Enter Product 1 Quantity:");
        double qty1 = input.nextDouble();
        System.out.println("Enter Product 1 Rate:");
        double rate1 = input.nextDouble();
        System.out.println("Enter Product 1 HSN Code:");
        input.nextLine(); // consume leftover newline
        String hsn1 = input.nextLine();
        System.out.println("Enter Product 1 Tax %:");
        double tax1 = input.nextDouble();
        input.nextLine();

        // --- Product 2 ---
        System.out.println("\nEnter Product 2 Code:");
        String code2 = input.nextLine();
        System.out.println("Enter Product 2 Name:");
        String name2 = input.nextLine();
        System.out.println("Enter Product 2 Quantity:");
        double qty2 = input.nextDouble();
        System.out.println("Enter Product 2 Rate:");
        double rate2 = input.nextDouble();
        System.out.println("Enter Product 2 HSN Code:");
        input.nextLine();
        String hsn2 = input.nextLine();
        System.out.println("Enter Product 2 Tax %:");
        double tax2 = input.nextDouble();
        input.nextLine();

        // --- Product 3 ---
        System.out.println("\nEnter Product 3 Code:");
        String code3 = input.nextLine();
        System.out.println("Enter Product 3 Name:");
        String name3 = input.nextLine();
        System.out.println("Enter Product 3 Quantity:");
        double qty3 = input.nextDouble();
        System.out.println("Enter Product 3 Rate:");
        double rate3 = input.nextDouble();
        System.out.println("Enter Product 3 HSN Code:");
        input.nextLine();
        String hsn3 = input.nextLine();
        System.out.println("Enter Product 3 Tax %:");
        double tax3 = input.nextDouble();
        input.nextLine();

        // --- Product 4 ---
        System.out.println("\nEnter Product 4 Code:");
        String code4 = input.nextLine();
        System.out.println("Enter Product 4 Name:");
        String name4 = input.nextLine();
        System.out.println("Enter Product 4 Quantity:");
        double qty4 = input.nextDouble();
        System.out.println("Enter Product 4 Rate:");
        double rate4 = input.nextDouble();
        System.out.println("Enter Product 4 HSN Code:");
        input.nextLine();
        String hsn4 = input.nextLine();
        System.out.println("Enter Product 4 Tax %:");
        double tax4 = input.nextDouble();
        input.nextLine();

        // --- Product 5 ---
        System.out.println("\nEnter Product 5 Code:");
        String code5 = input.nextLine();
        System.out.println("Enter Product 5 Name:");
        String name5 = input.nextLine();
        System.out.println("Enter Product 5 Quantity:");
        double qty5 = input.nextDouble();
        System.out.println("Enter Product 5 Rate:");
        double rate5 = input.nextDouble();
        System.out.println("Enter Product 5 HSN Code:");
        input.nextLine();
        String hsn5 = input.nextLine();
        System.out.println("Enter Product 5 Tax %:");
        double tax5 = input.nextDouble();
        input.nextLine();

        // --- Product 6 ---
        System.out.println("\nEnter Product 6 Code:");
        String code6 = input.nextLine();
        System.out.println("Enter Product 6 Name:");
        String name6 = input.nextLine();
        System.out.println("Enter Product 6 Quantity:");
        double qty6 = input.nextDouble();
        System.out.println("Enter Product 6 Rate:");
        double rate6 = input.nextDouble();
        System.out.println("Enter Product 6 HSN Code:");
        input.nextLine();
        String hsn6 = input.nextLine();
        System.out.println("Enter Product 6 Tax %:");
        double tax6 = input.nextDouble();
        input.nextLine();

        // --- Product 7 ---
        System.out.println("\nEnter Product 7 Code:");
        String code7 = input.nextLine();
        System.out.println("Enter Product 7 Name:");
        String name7 = input.nextLine();
        System.out.println("Enter Product 7 Quantity:");
        double qty7 = input.nextDouble();
        System.out.println("Enter Product 7 Rate:");
        double rate7 = input.nextDouble();
        System.out.println("Enter Product 7 HSN Code:");
        input.nextLine();
        String hsn7 = input.nextLine();
        System.out.println("Enter Product 7 Tax %:");
        double tax7 = input.nextDouble();
        input.nextLine();

        // --- Calculate amounts including tax ---
        double amount1 = qty1 * rate1 * (1 + tax1 / 100);
        double amount2 = qty2 * rate2 * (1 + tax2 / 100);
        double amount3 = qty3 * rate3 * (1 + tax3 / 100);
        double amount4 = qty4 * rate4 * (1 + tax4 / 100);
        double amount5 = qty5 * rate5 * (1 + tax5 / 100);
        double amount6 = qty6 * rate6 * (1 + tax6 / 100);
        double amount7 = qty7 * rate7 * (1 + tax7 / 100);

        double subtotal = amount1 + amount2 + amount3 + amount4 + amount5 + amount6 + amount7;
        double discount = subtotal * 0.006368; // 0.6368%
        double grandTotal = subtotal - discount;

        // --- Print invoice ---
        System.out.println("+-----------+---------------------------------------------------+---------------------------------------+");
        System.out.println("| Bill To:  |                                                   |   Ship To:                            |");
        System.out.println("+-----------+---------------------------------------------------+---------------------------------------+");
        System.out.printf(" %s                                                         %s\n", billToName, shipToName);
        System.out.printf(" %s                                       %s\n", billToAddress, shipToAddress);
        System.out.printf(" %s                                       %s\n", billToGstin, shipToGstin);
        System.out.printf(" Contact: %s                                          Contact: %s\n", billToContact, shipToContact);
        System.out.printf(" %s                                       %s\n", billToEmail, shipToEmail);

        System.out.println("+-----+--------------+------------------+----------+----------+-------+--------+----+-------------------+");
        System.out.println(" S.No | Product Code |   Product Name   | HSN code | Quantity | Units | Rate   |Tax | Amount ");
        System.out.printf(" 1   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code1, name1, hsn1, qty1, rate1, tax1, amount1);
        System.out.printf(" 2   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code2, name2, hsn2, qty2, rate2, tax2, amount2);
        System.out.printf(" 3   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code3, name3, hsn3, qty3, rate3, tax3, amount3);
        System.out.printf(" 4   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code4, name4, hsn4, qty4, rate4, tax4, amount4);
        System.out.printf(" 5   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code5, name5, hsn5, qty5, rate5, tax5, amount5);
        System.out.printf(" 6   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code6, name6, hsn6, qty6, rate6, tax6, amount6);
        System.out.printf(" 7   | %-12s | %-16s | %-8s | %.0f       | nos   | %.2f | %.2f%% | %.2f\n", code7, name7, hsn7, qty7, rate7, tax7, amount7);

        System.out.println("+-----+--------------+------------------+----------+----------+-------+--------+----+-------------------+");
        System.out.printf("                                                                        Total:      | %.2f\n", subtotal);
        System.out.printf("                                                                        Discounts:  | %.2f\n", discount);
        System.out.printf("                                                                        Grand Total:| %.2f\n", grandTotal);
        System.out.println("                                                                       +------------+-------------------+");
    }
}
