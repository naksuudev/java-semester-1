import java.util.Scanner;

public class SPM {

    public static void main(String[] args) {

        // PEMBETULAN: Guna System.in tanpa simbol ***.
        Scanner input = new Scanner(System.in);

        int choice;

        do {
            // Declaration
            double CGPA, income;
            String name, institution;
            int interest;

            // Input
            System.out.print("Enter name: ");
            name = input.nextLine();

            System.out.println("\nSelect Field of Interest:");
            System.out.println("1. Science");
            System.out.println("2. Arts");
            System.out.println("3. Technical");

            do {
                System.out.print("Enter field of interest: ");
                interest = input.nextInt();

                if (interest < 1 || interest > 3) {
                    System.out.println("Please enter 1, 2, or 3.");
                }
            } while (interest < 1 || interest > 3);

            do {
                System.out.print("Enter CGPA: ");

                // PEMBETULAN: Asalnya interest = input.nextInt().
                // Simpan dalam CGPA, bukan interest.
                // Guna nextDouble() supaya boleh baca perpuluhan.
                CGPA = input.nextDouble();

                if (CGPA < 0 || CGPA > 4.00) {
                    System.out.println("Please enter within 0.00-4.00.");
                }

                // PEMBETULAN: Asalnya semak interest > 4.00.
                // Kedua-dua syarat mesti semak CGPA.
            } while (CGPA < 0 || CGPA > 4.00);

            // TAMBAHAN: Pastikan pendapatan tidak negatif.
            do {
                System.out.print("Enter household income (RM): ");
                income = input.nextDouble();

                if (income < 0) {
                    System.out.println("Income cannot be negative.");
                }
            } while (income < 0);

            // Determine the institution using nested if-else.
            if (CGPA >= 3.50) {
                institution = "Public University (IPTA)";
            } else if (CGPA >= 2.50) {
                if (interest == 3) {
                    institution = "Private University (IPTS)";
                } else if (interest == 1) {
                    institution = "Polytechnic";
                } else {
                    institution = "Community College";
                }
            } else if (CGPA >= 2.00) {
                institution = "Skills Training Institutes (ILKA)";
            } else {
                institution = "Reskilling Programs";
            }

            System.out.println("\n--- Recommended Institution ---");

            // PEMBETULAN: Asalnya institution sudah ditentukan,
            // tetapi tidak dipaparkan.
            System.out.println("Name: " + name);
            System.out.println("Recommended Institution: " + institution);

            // PEMBETULAN: Paparkan jurang hanya jika CGPA < 3.50,
            // supaya tidak keluar nilai negatif atau mesej mengelirukan.
            if (CGPA < 3.50) {
                double cgpa_gap = 3.50 - CGPA;

                System.out.printf(
                    "You need %.2f more CGPA points to reach the minimum for IPTA.%n",
                    cgpa_gap
                );
            } else {
                System.out.println("You meet the minimum CGPA for IPTA.");
            }

            // Penilaian ini menggunakan syarat dalam latihan asal.
            System.out.println("\n--- Financial Aid Evaluation ---");

            if (income <= 4000) {
                System.out.println(
                    "Financial Aid Status: Eligible for PTPTN / Government Scholarship"
                );
            } else {
                System.out.println(
                    "Financial Aid Status: Consider private sponsorship or education loan"
                );
            }

            // Paparkan kedudukan pendapatan berbanding had RM4000.
            double income_gap = income - 4000;

            if (income_gap < 0) {
                System.out.printf(
                    "Income Status: RM%.2f below the threshold.%n",
                    -income_gap
                );
            } else if (income_gap > 0) {
                System.out.printf(
                    "Income Status: RM%.2f above the threshold.%n",
                    income_gap
                );
            } else {
                System.out.println("Income Status: Exactly at the threshold.");
            }

            // Tanya sehingga pengguna masukkan 1 atau 0.
            do {
                System.out.print(
                    "\nMasukkan 1 untuk teruskan atau 0 untuk keluar: "
                );
                choice = input.nextInt();

                // PEMBETULAN: Buang baki newline selepas nextInt().
                // Tanpa ini, input nama akan terlangkau pada pusingan seterusnya.
                input.nextLine();

                if (choice != 1 && choice != 0) {
                    System.out.println("Sila masukkan 1 atau 0 sahaja.");
                }
            } while (choice != 1 && choice != 0);

        } while (choice == 1);

        System.out.println("Program tamat.");
        input.close();
    }
}