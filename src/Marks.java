import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {

        // University Header
        System.out.println("\n\t\t\t   Dedan Kimathi University of Technology");
        System.out.println("\t\t\t      School of Computer Science & IT");
        System.out.println("\t\t\t       Department of Computer Science");
        System.out.println("\t\t\t        Academic Year: 2024/2025");
        System.out.println("\t\t\t   STUDENT MARKSHEET (SECOND YEAR RESULTS)");
        System.out.println("--------------------------------------------------------------------------------------\n");

        Scanner input = new Scanner(System.in);

        // STUDENT 1
        System.out.print("Enter Registration Number for Student 1: ");
        String regStudent1 = input.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName1 = input.nextLine();

        System.out.println("\n--- Enter Marks for Student 1 ---");
        System.out.print("CCS 2207: "); int s1_m1 = input.nextInt();
        System.out.print("CCS 2208: "); int s1_m2 = input.nextInt();
        System.out.print("CCS 2209: "); int s1_m3 = input.nextInt();
        System.out.print("CCS 2210: "); int s1_m4 = input.nextInt();
        System.out.print("CCS 2211: "); int s1_m5 = input.nextInt();
        System.out.print("SMA 2215: "); int s1_m6 = input.nextInt();
        System.out.print("IGS 2202: "); int s1_m7 = input.nextInt();
        input.nextLine();

        int total1 = s1_m1 + s1_m2 + s1_m3 + s1_m4 + s1_m5 + s1_m6 + s1_m7;
        double avg1 = total1 / 7.0;
        String avgF1 = String.format("%.2f", avg1);


        // STUDENT 2
        System.out.print("\nEnter Registration Number for Student 2: ");
        String regStudent2 = input.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName2 = input.nextLine();

        System.out.println("\n--- Enter Marks for Student 2 ---");
        System.out.print("CCS 2207: "); int s2_m1 = input.nextInt();
        System.out.print("CCS 2208: "); int s2_m2 = input.nextInt();
        System.out.print("CCS 2209: "); int s2_m3 = input.nextInt();
        System.out.print("CCS 2210: "); int s2_m4 = input.nextInt();
        System.out.print("CCS 2211: "); int s2_m5 = input.nextInt();
        System.out.print("SMA 2215: "); int s2_m6 = input.nextInt();
        System.out.print("IGS 2202: "); int s2_m7 = input.nextInt();
        input.nextLine();

        int total2 = s2_m1 + s2_m2 + s2_m3 + s2_m4 + s2_m5 + s2_m6 + s2_m7;
        double avg2 = total2 / 7.0;
        String avgF2 = String.format("%.2f", avg2);


        // STUDENT 3
        System.out.print("\nEnter Registration Number for Student 3: ");
        String regStudent3 = input.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName3 = input.nextLine();

        System.out.println("\n--- Enter Marks for Student 3 ---");
        System.out.print("CCS 2207: "); int s3_m1 = input.nextInt();
        System.out.print("CCS 2208: "); int s3_m2 = input.nextInt();
        System.out.print("CCS 2209: "); int s3_m3 = input.nextInt();
        System.out.print("CCS 2210: "); int s3_m4 = input.nextInt();
        System.out.print("CCS 2211: "); int s3_m5 = input.nextInt();
        System.out.print("SMA 2215: "); int s3_m6 = input.nextInt();
        System.out.print("IGS 2202: "); int s3_m7 = input.nextInt();
        input.nextLine();

        int total3 = s3_m1 + s3_m2 + s3_m3 + s3_m4 + s3_m5 + s3_m6 + s3_m7;
        double avg3 = total3 / 7.0;
        String avgF3 = String.format("%.2f", avg3);


        // STUDENT 4
        System.out.print("\nEnter Registration Number for Student 4: ");
        String regStudent4 = input.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName4 = input.nextLine();

        System.out.println("\n--- Enter Marks for Student 4 ---");
        System.out.print("CCS 2207: "); int s4_m1 = input.nextInt();
        System.out.print("CCS 2208: "); int s4_m2 = input.nextInt();
        System.out.print("CCS 2209: "); int s4_m3 = input.nextInt();
        System.out.print("CCS 2210: "); int s4_m4 = input.nextInt();
        System.out.print("CCS 2211: "); int s4_m5 = input.nextInt();
        System.out.print("SMA 2215: "); int s4_m6 = input.nextInt();
        System.out.print("IGS 2202: "); int s4_m7 = input.nextInt();
        input.nextLine();

        int total4 = s4_m1 + s4_m2 + s4_m3 + s4_m4 + s4_m5 + s4_m6 + s4_m7;
        double avg4 = total4 / 7.0;
        String avgF4 = String.format("%.2f", avg4);


        // STUDENT 5
        System.out.print("\nEnter Registration Number for Student 5: ");
        String regStudent5 = input.nextLine();

        System.out.print("Enter Full Name: ");
        String fullName5 = input.nextLine();

        System.out.println("\n--- Enter Marks for Student 5 ---");
        System.out.print("CCS 2207: "); int s5_m1 = input.nextInt();
        System.out.print("CCS 2208: "); int s5_m2 = input.nextInt();
        System.out.print("CCS 2209: "); int s5_m3 = input.nextInt();
        System.out.print("CCS 2210: "); int s5_m4 = input.nextInt();
        System.out.print("CCS 2211: "); int s5_m5 = input.nextInt();
        System.out.print("SMA 2215: "); int s5_m6 = input.nextInt();
        System.out.print("IGS 2202: "); int s5_m7 = input.nextInt();
        input.nextLine();

        int total5 = s5_m1 + s5_m2 + s5_m3 + s5_m4 + s5_m5 + s5_m6 + s5_m7;
        double avg5 = total5 / 7.0;
        String avgF5 = String.format("%.2f", avg5);


        // OUTPUT TABLE
        System.out.println("\n\n                               STUDENT SCORE SHEET");
        System.out.println("------------------------------------------------------------------------------------------------");
        System.out.println("Reg No.\t\t\tFull Name\t\tTotal Marks\tAverage");
        System.out.println("------------------------------------------------------------------------------------------------");

        System.out.println(regStudent1 + "\t" + fullName1 + "\t" + total1 + "\t\t" + avgF1);
        System.out.println(regStudent2 + "\t" + fullName2 + "\t\t" + total2 + "\t\t" + avgF2);
        System.out.println(regStudent3 + "\t" + fullName3 + "\t\t" + total3 + "\t\t" + avgF3);
        System.out.println(regStudent4 + "\t" + fullName4 + "\t" + total4 + "\t\t" + avgF4);
        System.out.println(regStudent5 + "\t" + fullName5 + "\t\t" + total5 + "\t\t" + avgF5);
        System.out.println("------------------------------------------------------------------------------------------------");

        input.close();
    }
}
