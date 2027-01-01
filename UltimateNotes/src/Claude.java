import java.util.Scanner;

/*
 =====================================================================
  ULTIMATE NOTES - DRC1113 PROGRAMMING TECHNIQUE (HOT1)
  Semua dalam SATU class. Run -> pilih menu -> tengok contoh berjalan.
 =====================================================================

  ---------------------------------------------------------------
  A. ANALISIS PAST YEAR PAPER
  ---------------------------------------------------------------
  Paper 1: Klook car rental      (Java)  -> if-else sahaja, TIADA loop
  Paper 2: MyCourier Apr 2023    (C)     -> while sentinel + if-else
  Paper 3: SPM pathway Apr 2025  (C)     -> for + do-while + nested if
  Paper 4: Electricity usage     (Java)  -> do-while + for + counters

  Konsep                   | Klook | Courier | SPM | Electricity
  -------------------------+-------+---------+-----+------------
  if / else if / else      |  YES  |   YES   | YES |    YES
  nested if                |  YES  |   YES   | YES |    YES
  for (counter-controlled) |   -   |    -    | YES |    YES
  do-while (Y/N continue)  |   -   |    -    | YES |    YES
  while (sentinel/exit)    |   -   |   YES   |  -  |     -
  input validation loop    |  age  |   ID    | YES |     -
  accumulator (total +=)   |   -   | balance |  -  |    YES
  counter untuk summary    |   -   |    -    |  -  |    YES
  switch                   | boleh | boleh   |boleh|  boleh
  printf %.2f              |  YES  |   YES   | YES |    YES

  Pattern yang SELALU keluar:
  1. Input -> proses (if-else ikut jadual) -> output berformat.
  2. Jadual (Table 1 / Table 2) = if-else ladder. Marks paling besar
     (20 - 39 / 90) ada kat decision-making. Setiap kategori kena ada.
  3. Rumus ringkas: gap = nilai - had, total = jumlah, balance = a - b.
  4. Loop ulang: "continue? Y/N" (do-while) ATAU sentinel (while).
  5. Output kena ikut sample EXACT (ruang, titik dua, 2 decimal).
  6. Marks "error-free" + "indentation" = mudah, jangan hilang.

  Jebakan dalam paper:
  - Courier: teks tulis "0.1% discount" tapi sample 432.00 = 480 x 0.90
    (iaitu 10%). Bila teks & sample bercanggah, IKUT SAMPLE.
  - Courier: balance dibawa ke round seterusnya (balance += topUp - total).
  - Electricity: High -> automatik NOT eligible. Kategori kena DOWNGRADE
    kalau syarat gap tak lepas (High->Moderate, Moderate->Low).
  - Klook: first hour free HANYA kalau jam > 12.
  - Klook: price print "RM17.0" (double biasa), bukan %.2f.
  - Electricity: guna ladder (>400, >200, else) supaya tiada "lubang"
    antara 200 dan 201 bila guna double.

  Ramalan: HOT1 akan datang kemungkinan besar Java, ada jadual
  kategori + do-while Y/N + for untuk input berulang + kiraan gap +
  summary di hujung. Drill 4 template di PART 5.

  ---------------------------------------------------------------
  B. CHEAT SHEET SYNTAX
  ---------------------------------------------------------------
  Scanner  : input.nextInt() / nextDouble() / next() / nextLine()
  Char     : input.next().charAt(0)
  String   : s.equals("Y")  (JANGAN guna ==)   s.equalsIgnoreCase("y")
  Logik    : &&  ||  !        Banding: == != < > <= >=
  Compound : x += 5;  x++;  x--;
  Output   : System.out.printf("%.2f%n", value);   %d int, %s String,
             %c char, %.2f double 2 tempat perpuluhan
  Scanner pitfall: lepas nextInt()/nextDouble(), ada '\n' tertinggal.
             Sebelum nextLine() untuk nama, panggil input.nextLine();
             sekali untuk buang newline tu.
*/

public class UltimateNotes {

    // satu Scanner untuk semua method (jangan buat banyak Scanner)
    static Scanner input = new Scanner(System.in);

    // =============================================================
    // MAIN MENU (ini pun contoh: do-while + switch case)
    // =============================================================
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n========== ULTIMATE NOTES MENU ==========");
            System.out.println("1. if / else if / else / nested if");
            System.out.println("2. switch case");
            System.out.println("3. AUTOMATIC loop (while, do-while, for)");
            System.out.println("4. NON-AUTOMATIC loop (while, do-while)");
            System.out.println("5. break & continue");
            System.out.println("6. Template: Electricity (Java)");
            System.out.println("7. Template: MyCourier (sentinel while)");
            System.out.println("8. Template: SPM pathway (for + do-while)");
            System.out.println("9. Template: Klook (if-else sahaja)");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1: partIfElse();          break;
                case 2: partSwitch();          break;
                case 3: partAutomaticLoop();   break;
                case 4: partNonAutomaticLoop(); break;
                case 5: partBreakContinue();   break;
                case 6: examElectricity();     break;
                case 7: examCourier();         break;
                case 8: examSPM();             break;
                case 9: examKlook();           break;
                case 0: System.out.println("Bye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);   // do-while: menu keluar sekurang-kurangnya 1 kali

        input.close();
    }

    // =============================================================
    // PART 1: IF / ELSE IF / ELSE
    // Guna bila: ada JULAT nilai (CGPA 2.50 - 3.49) atau syarat
    // gabungan (&&, ||). Ini yang paling banyak keluar dalam paper.
    // =============================================================
    static void partIfElse() {
        double cgpa;
        int field;
        String institution;

        System.out.print("Enter CGPA: ");
        cgpa = input.nextDouble();
        System.out.print("Field (1=Science, 2=Arts, 3=Technical): ");
        field = input.nextInt();

        // 1) if-else ladder: SUSUN dari julat tertinggi ke terendah.
        //    Branch atas dah "tapis" nilai, jadi tak perlu tulis
        //    cgpa >= 2.50 && cgpa < 3.50 (cukup cgpa >= 2.50).
        if (cgpa >= 3.50) {
            institution = "Public University (IPTA)";
        }
        else if (cgpa >= 2.50) {
            // 2) NESTED if: syarat dalam syarat (julat CGPA, lepas tu field)
            if (field == 3) {
                institution = "Private University (IPTS)";
            }
            else if (field == 1) {
                institution = "Polytechnic";
            }
            else {
                institution = "Community College";
            }
        }
        else if (cgpa >= 2.00) {
            institution = "Skills Training Institutes (ILKA)";
        }
        else {
            institution = "Reskilling Programs";
        }
        System.out.println("Institution : " + institution);

        // 3) Rumus gap + if-else untuk mesej above / below
        double cgpaGap = 3.50 - cgpa;
        if (cgpaGap > 0) {
            System.out.printf("You need %.2f more CGPA to reach IPTA%n", cgpaGap);
        }
        else {
            System.out.printf("You are %.2f points above the IPTA minimum%n", -cgpaGap);
        }

        // 4) Operator logik: && (kedua-dua benar), || (salah satu), ! (songsang)
        //    Contoh Courier: exclusive rate HANYA bila topUp 500 DAN berat > 5
        //    if (topUp == 500 && weight > 5) { ... }
    }

    // =============================================================
    // PART 2: SWITCH CASE
    // Guna bila: pilihan menu NILAI TEPAT (1,2,3 atau 'Y','N').
    // TAK BOLEH guna untuk julat (cgpa >= 3.5) -> guna if-else.
    // Wajib ada break, kalau tak jadi "fall-through".
    // =============================================================
    static void partSwitch() {
        int houseType;
        String houseName;

        System.out.print("House type (1=Apartment, 2=Terrace, 3=Bungalow): ");
        houseType = input.nextInt();

        // switch int: setara dengan if (houseType == 1) ... else if ...
        switch (houseType) {
            case 1:
                houseName = "Apartment";
                break;
            case 2:
                houseName = "Terrace";
                break;
            case 3:
                houseName = "Bungalow";
                break;
            default:                       // setara dengan else
                houseName = "Unknown";
        }
        System.out.println("House : " + houseName);

        // switch char + fall-through yang SENGAJA (Y atau y = sama)
        System.out.print("Continue? (Y/N): ");
        char ans = input.next().charAt(0);
        switch (ans) {
            case 'Y':                      // tiada break -> jatuh ke case 'y'
            case 'y':
                System.out.println("Continue...");
                break;
            case 'N':
            case 'n':
                System.out.println("Stop.");
                break;
            default:
                System.out.println("Invalid answer");
        }
    }

    // =============================================================
    // PART 3: AUTOMATIC LOOP
    // Maksud: bilangan ulang DIKETAHUI / ditetapkan dulu (counter
    // berhenti sendiri). Contoh paper: "number of appliances",
    // "number of students" -> guna FOR.
    // 4 bahagian wajib: (1) init counter  (2) syarat  (3) isi loop
    //                   (4) UPDATE counter
    // =============================================================
    static void partAutomaticLoop() {
        double number, total = 0;
        int counter;
        int version;

        System.out.println("Pilih: 1=while  2=do-while  3=for");
        version = input.nextInt();

        switch (version) {

            // ---------- AUTOMATIC WHILE ----------
            // Semak syarat DULU, baru masuk. Boleh jadi 0 kali.
            case 1:
                counter = 0;                          // (1) init
                while (counter < 3) {                 // (2) syarat
                    System.out.print("Masukkan nombor : ");
                    number = input.nextDouble();
                    total = total + number;           // accumulator
                    counter = counter + 1;            // (4) update - JANGAN LUPA
                }
                // JEBAKAN: kalau counter = counter + 1 terletak LUAR
                // kurungan while, loop tak habis (infinite loop).
                break;

            // ---------- AUTOMATIC DO-WHILE ----------
            // Isi loop jalan DULU, baru semak syarat. Min 1 kali.
            // Ada ; selepas while(...)
            case 2:
                counter = 0;
                do {
                    System.out.print("Masukkan nombor : ");
                    number = input.nextDouble();
                    total = total + number;
                    counter = counter + 1;
                } while (counter < 3);                // <- ada titik bertitik
                break;

            // ---------- AUTOMATIC FOR ----------
            // init; syarat; update dalam satu baris. PALING SELAMAT.
            // Sama dengan paper: for appliance 1..n
            default:
                for (counter = 0; counter < 3; counter = counter + 1) {   // counter++
                    System.out.print("Masukkan nombor : ");
                    number = input.nextDouble();
                    total = total + number;
                }
        }
        System.out.println("total: " + total);

        // Bila nak guna n dari user (macam paper Electricity):
        //   for (int i = 1; i <= n; i++) {
        //       System.out.print("Enter usage for appliance " + i + " (kWh): ");
        //       total += input.nextDouble();      // total += x  ==  total = total + x
        //   }
        // Ingat: total mesti diset = 0 SEBELUM loop (accumulator).
    }

    // =============================================================
    // PART 4: NON-AUTOMATIC LOOP
    // Maksud: bilangan ulang TIDAK diketahui. User / data yang
    // tentukan bila berhenti. Contoh paper: "Do you want to continue?
    // (Y/N)", "ID salah -> exit". Tak ada counter++ yang mengawal.
    // =============================================================
    static void partNonAutomaticLoop() {
        double number, total = 0;
        char again;
        int version;

        System.out.println("Pilih: 1=while(y/n)  2=do-while(Y/N)  3=sentinel  4=validation");
        version = input.nextInt();

        switch (version) {

            // ---------- NON-AUTOMATIC WHILE (flag char) ----------
            // Wajib initialize again = 'y' supaya masuk loop kali pertama.
            case 1:
                again = 'y';
                while (again == 'y') {
                    System.out.print("Enter number: ");
                    number = input.nextDouble();
                    total = total + number;
                    // update: tanya user (ini "counter update" bagi non-automatic)
                    System.out.print("Enter y to repeat or n to stop : ");
                    again = input.next().charAt(0);
                }
                System.out.println("Total: " + total);
                break;

            // ---------- NON-AUTOMATIC DO-WHILE (paling kerap dalam paper) ----------
            // SPM & Electricity: "Do you want to continue? (Y/N)"
            // Tak perlu init again, sebab body jalan dulu.
            case 2:
                do {
                    System.out.print("Enter number: ");
                    number = input.nextDouble();
                    total = total + number;

                    System.out.print("Do you want to continue? (Y/N): ");
                    again = input.next().charAt(0);
                } while (again == 'Y' || again == 'y');   // terima huruf besar & kecil
                System.out.println("Total: " + total);
                break;

            // ---------- NON-AUTOMATIC WHILE (SENTINEL) ----------
            // Courier: ID betul -> proses; ID salah -> keluar sistem.
            // Pattern: BACA dulu -> while(syarat) { proses; BACA lagi }
            case 3:
                int id;
                System.out.print("Enter ID (57 to proceed, other to exit): ");
                id = input.nextInt();                     // baca pertama
                while (id == 57) {
                    System.out.println("Processing...");
                    System.out.print("Enter ID (57 to proceed, other to exit): ");
                    id = input.nextInt();                 // baca semula (WAJIB)
                }
                System.out.println("--- Exit the system ---");
                break;

            // ---------- INPUT VALIDATION (do-while) ----------
            // SPM: CGPA mesti 0.00 - 4.00. Ulang selagi SALAH.
            default:
                double cgpa;
                do {
                    System.out.print("Enter CGPA (0.00 - 4.00): ");
                    cgpa = input.nextDouble();
                    if (cgpa < 0.00 || cgpa > 4.00) {
                        System.out.println("Invalid! Try again.");
                    }
                } while (cgpa < 0.00 || cgpa > 4.00);
                System.out.println("Valid CGPA: " + cgpa);
        }

        // PERBEZAAN RINGKAS
        //  AUTOMATIC     : tahu berapa kali -> for (atau while + counter)
        //  NON-AUTOMATIC : user/data tentukan -> do-while Y/N atau sentinel while
        //  while    : semak dulu (boleh 0 kali)
        //  do-while : jalan dulu (min 1 kali), ada ; di hujung
    }

    // =============================================================
    // PART 5: BREAK & CONTINUE (bonus, jarang keluar tapi berguna)
    // =============================================================
    static void partBreakContinue() {
        int i;
        // break = keluar loop terus
        for (i = 1; i <= 10; i++) {
            if (i == 4) {
                break;                     // berhenti di 4
            }
            System.out.print(i + " ");     // 1 2 3
        }
        System.out.println();

        // continue = langkau pusingan ini, terus ke pusingan seterusnya
        for (i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;                  // langkau 3
            }
            System.out.print(i + " ");     // 1 2 4 5
        }
        System.out.println();
        // JEBAKAN: continue dalam while tanpa update counter -> infinite loop.
    }

    // =============================================================
    // TEMPLATE A: ELECTRICITY USAGE (Java)
    // Pattern: do-while(Y/N) + switch house type + for (appliances)
    //          + accumulator + gap + downgrade + counters + summary.
    // =============================================================
    static void examElectricity() {
        // counter untuk SUMMARY (diset 0 SEBELUM loop, naik dalam loop)
        int totalHouseholds = 0;
        int low = 0, moderate = 0, high = 0;
        int eligible = 0, partial = 0, notEligible = 0;
        char again;

        System.out.println("====================================");
        System.out.println("Electricity Usage Evaluation");
        System.out.println("====================================");

        do {                                           // NON-AUTOMATIC (user decide)
            totalHouseholds++;
            System.out.println("Household " + totalHouseholds);

            input.nextLine();                          // buang '\n' sebelum nextLine
            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.println("Select House Type:\n1. Apartment\n2. Terrace\n3. Bungalow");
            System.out.print("Enter choice: ");
            int type = input.nextInt();
            String typeName;
            switch (type) {
                case 1:  typeName = "Apartment"; break;
                case 2:  typeName = "Terrace";   break;
                default: typeName = "Bungalow";
            }

            System.out.print("Enter number of appliances: ");
            int n = input.nextInt();

            double totalUsage = 0;                     // accumulator
            for (int i = 1; i <= n; i++) {             // AUTOMATIC (n diketahui)
                System.out.print("Enter usage for appliance " + i + " (kWh): ");
                totalUsage += input.nextDouble();
            }

            double usageGap = totalUsage - 300;

            // Langkah 1: kelaskan ikut USAGE dulu (1=Low 2=Moderate 3=High)
            int level;
            if (totalUsage > 400)      level = 3;
            else if (totalUsage > 200) level = 2;
            else                       level = 1;

            // Langkah 2: semak syarat GAP. Gagal -> DOWNGRADE satu tahap.
            if (level == 3 && !(usageGap > 0)) {
                level = 2;                             // High -> Moderate
            }
            else if (level == 2 && !(usageGap <= 0)) {
                level = 1;                             // Moderate -> Low
            }
            // level == 1 (Low): kalau gagal pun kekal Low

            String category, recommendation;
            if (level == 3) {
                category = "High";
                recommendation = "Reduce electricity usage immediately.";
                high++;
            }
            else if (level == 2) {
                category = "Moderate";
                recommendation = "Monitor usage to avoid increase.";
                moderate++;
            }
            else {
                category = "Low";
                recommendation = "Efficient usage. Maintain current practice.";
                low++;
            }

            // Rebate: High = automatik Not Eligible (ikut kategori SELEPAS adjust)
            String rebate;
            if (level == 3 || totalUsage > 300) {
                rebate = "Not Eligible";
                notEligible++;
            }
            else if (type == 1) {                      // usage <= 300 & Apartment
                rebate = "Eligible for Rebate";
                eligible++;
            }
            else {                                     // usage <= 300 & bukan Apartment
                rebate = "Partial Rebate";
                partial++;
            }

            System.out.println("\nName : " + name + "  |  House : " + typeName);
            System.out.println("--- Usage Summary ---");
            System.out.println("Total Usage : " + totalUsage + " kWh");
            if (usageGap > 0) {
                System.out.println("Usage Gap : " + usageGap + " kWh above recommended usage");
            }
            else if (usageGap < 0) {
                System.out.println("Usage Gap : " + (-usageGap) + " kWh below recommended usage");
            }
            else {
                System.out.println("Usage Gap : 0 kWh (exactly at recommended usage)");
            }
            System.out.println("Category : " + category);
            System.out.println("--- Rebate Status ---");
            System.out.println("Eligibility : " + rebate);
            System.out.println("Recommendation : " + recommendation);

            System.out.print("\nDo you want to continue? (Y/N): ");
            again = input.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("====================================");
        System.out.println("Program Terminated");
        System.out.println("====================================");
        System.out.println("===== SUMMARY =====");
        System.out.println("Total Households: " + totalHouseholds);
        System.out.println("Usage Category:");
        System.out.println("Low: " + low);
        System.out.println("Moderate: " + moderate);
        System.out.println("High: " + high);
        System.out.println("Rebate Eligibility:");
        System.out.println("Eligible for Rebate: " + eligible);
        System.out.println("Partial Rebate: " + partial);
        System.out.println("Not Eligible: " + notEligible);
    }

    // =============================================================
    // TEMPLATE B: MYCOURIER (sentinel while, dari paper C, ditukar Java)
    // Pattern: baca ID -> while (ID betul) { input, if-else, kira,
    //          output, baca ID semula } + balance dibawa antara round.
    // =============================================================
    static void examCourier() {
        final int VALID_ID = 57;       // 2 digit akhir matric ID
        double balance = 0;            // dibawa ke round seterusnya (state)

        System.out.print("Enter ID number: ");
        int id = input.nextInt();                       // baca pertama (sentinel)

        while (id == VALID_ID) {                        // NON-AUTOMATIC (sentinel)
            System.out.print("Enter amount to top up [RM100, RM300 or RM500 only]: ");
            int topUp = input.nextInt();
            System.out.print("Enter destination location [1: Indonesia, 2: Singapore]: ");
            int dest = input.nextInt();
            System.out.print("Enter weight in kg: ");
            double weight = input.nextDouble();
            System.out.print("Select courier provider [1: Jani, 2: EMS, 3: FeDex, 4: Qexpress, 5: J&T]: ");
            int courier = input.nextInt();

            String destName = "", courierName = "";
            double rate = 0;
            boolean valid = true;

            // Decision: destination, kemudian courier (nested)
            if (dest == 1) {
                destName = "Indonesia";
                if (courier == 1)      { courierName = "Jani"; rate = 87.50; }
                else if (courier == 2) { courierName = "EMS";  rate = 121.00; }
                else                   { valid = false; }
            }
            else if (dest == 2) {
                destName = "Singapore";
                if (courier == 3)      { courierName = "FeDex";    rate = 34.00; }
                else if (courier == 4) { courierName = "Qexpress"; rate = 80.00; }
                else if (courier == 5) { courierName = "J&T";      rate = 52.00; }
                else                   { valid = false; }
            }
            else {
                valid = false;
            }

            if (valid) {
                double totalPrice = rate * weight;

                // Exclusive rate: topUp 500 DAN berat > 5kg
                // (Teks paper: 0.1%, tapi sample 480 -> 432 = 10%. IKUT SAMPLE)
                if (topUp == 500 && weight > 5) {
                    totalPrice = totalPrice - (totalPrice * 0.10);
                }

                balance = balance + topUp - totalPrice;     // termasuk balance lama

                System.out.println("Output:");
                System.out.println("Top up amount (RM): " + topUp);
                System.out.println("Destination: " + destName);
                System.out.printf("Weight (kg): %.2f%n", weight);
                System.out.println("Courier: " + courierName);
                System.out.printf("Total (RM): %.2f%n", totalPrice);
                System.out.printf("Balance e-wallet (RM): %.2f%n", balance);
            }
            else {
                System.out.println("Invalid destination / courier combination!");
            }

            System.out.print("Enter ID number: ");
            id = input.nextInt();         // baca semula. JANGAN LUPA, kalau tak infinite loop
        }
        System.out.println("--- Exit the system ---");
    }

    // =============================================================
    // TEMPLATE C: SPM PATHWAY (dari paper C, ditukar Java)
    // Pattern: do-while (ulang keseluruhan) + for (N pelajar)
    //          + validation do-while + nested if + gap.
    // =============================================================
    static void examSPM() {
        char again;

        System.out.println("===============================");
        System.out.println("Student Admission Evaluation");
        System.out.println("===============================");

        do {                                            // NON-AUTOMATIC (Y/N)
            System.out.print("Enter the number of students to process: ");
            int n = input.nextInt();

            for (int i = 1; i <= n; i++) {              // AUTOMATIC (n pelajar)
                System.out.println("-------------------------------");
                System.out.println("Student " + i);
                System.out.println("-------------------------------");

                input.nextLine();                       // buang '\n'
                System.out.print("Enter student's name: ");
                String name = input.nextLine();

                double cgpa;
                do {                                    // validation CGPA
                    System.out.print("Enter CGPA (0.00 - 4.00): ");
                    cgpa = input.nextDouble();
                } while (cgpa < 0.00 || cgpa > 4.00);

                int field;
                do {                                    // validation field
                    System.out.println("Select Field of Interest:\n1. Science\n2. Arts\n3. Technical");
                    System.out.print("Enter your choice (1-3): ");
                    field = input.nextInt();
                } while (field < 1 || field > 3);

                System.out.print("Enter household income (RM): ");
                double income = input.nextDouble();

                // Institution (ladder + nested if)
                String institution;
                if (cgpa >= 3.50) {
                    institution = "Public University (IPTA)";
                }
                else if (cgpa >= 2.50) {
                    if (field == 3)      institution = "Private University (IPTS)";
                    else if (field == 1) institution = "Polytechnic";
                    else                 institution = "Community College";
                }
                else if (cgpa >= 2.00) {
                    institution = "Skills Training Institutes (ILKA)";
                }
                else {
                    institution = "Reskilling Programs";
                }

                double cgpaGap = 3.50 - cgpa;
                double incomeGap = income - 4000;

                System.out.println("\n--- Recommended Institution ---");
                System.out.println("Institution Type : " + institution);
                if (cgpaGap > 0) {
                    System.out.printf("CGPA Status : You need %.2f more CGPA to reach the minimum for IPTA%n", cgpaGap);
                }
                else {
                    System.out.printf("CGPA Status : You are %.2f points above the minimum CGPA for IPTA%n", -cgpaGap);
                }

                System.out.println("--- Financial Aid Evaluation ---");
                if (income <= 4000) {
                    System.out.println("Financial Aid Status : Eligible for PTPTN / Government Scholarship");
                    System.out.printf("Income Status : Your income is RM%.2f below the scholarship threshold%n", -incomeGap);
                }
                else {
                    System.out.println("Financial Aid Status : Not eligible for government aid");
                    System.out.printf("Income Status : Your income is RM%.2f above the scholarship threshold%n", incomeGap);
                }
            }

            System.out.print("\nDo you want to enter another student? (Y/N): ");
            again = input.next().charAt(0);
        } while (again == 'Y' || again == 'y');

        System.out.println("===============================");
        System.out.println("Program Terminated");
        System.out.println("===============================");
    }

    // =============================================================
    // TEMPLATE D: KLOOK CAR RENTAL (if-else sahaja, TIADA loop)
    // Pattern: early exit (umur < 18) + nested if (tourist -> vehicle
    //          -> hours) + formula bersyarat. 33 markah di decision!
    // =============================================================
    static void examKlook() {
        input.nextLine();                               // buang '\n'
        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Under 18 -> tamat terus. return = keluar method (dalam main: keluar program)
        if (age < 18) {
            System.out.println("------------------------------------------");
            System.out.println("******Rental Confirmation Details******");
            System.out.println("The renter is underage! The reservation process cannot be completed.");
            System.out.println("------------------------------------------");
            return;
        }

        System.out.print("Type of tourist (1=Local, 2=International): ");
        int tourist = input.nextInt();
        System.out.print("Type of vehicle (1=Compact, 2=Sedan, 3=MPV): ");
        int vehicle = input.nextInt();
        System.out.print("Number of hours: ");
        int hours = input.nextInt();

        String touristName, vehicleName = "";
        double price = 0;

        // Satu cabang untuk SETIAP kategori (6 kombinasi x 2 julat jam)
        if (tourist == 1) {
            touristName = "Local";
            if (vehicle == 1) {
                vehicleName = "Compact";
                if (hours <= 12) price = 10; else price = 7;
            }
            else if (vehicle == 2) {
                vehicleName = "Sedan";
                if (hours <= 12) price = 20; else price = 17;
            }
            else {
                vehicleName = "MPV";
                if (hours <= 12) price = 30; else price = 27;
            }
        }
        else {
            touristName = "International";
            if (vehicle == 1) {
                vehicleName = "Compact";
                if (hours <= 12) price = 25; else price = 20;
            }
            else if (vehicle == 2) {
                vehicleName = "Sedan";
                if (hours <= 12) price = 35; else price = 30;
            }
            else {
                vehicleName = "MPV";
                if (hours <= 12) price = 45; else price = 40;
            }
        }

        // Formula: (price * hour) - price for first hour
        // First hour free HANYA bila hours > 12
        double totalPrice;
        if (hours > 12) {
            totalPrice = (price * hours) - price;
        }
        else {
            totalPrice = price * hours;
        }

        System.out.println("------------------------------------------");
        System.out.println("******Rental Confirmation Details******");
        System.out.println("------------Renter Information-----------");
        System.out.println("Name >> " + name);
        System.out.println("Age >> " + age);
        System.out.println("Type of Tourist >> " + touristName);
        System.out.println();
        System.out.println("----------Payment Information------------");
        System.out.println("Type of vehicle >> " + vehicleName);
        System.out.println("Price per hour >> RM" + price);       // 17.0 ikut sample
        System.out.println("Number of hours >> " + hours);
        System.out.println("Total Rental Price >> RM" + totalPrice);
        System.out.println("\nThank you for choosing us  :)");
        System.out.println("------------------------------------------");
    }
}