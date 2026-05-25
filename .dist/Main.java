import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Campus c = new Campus();

        int choice;

        do {

            System.out.println("\n===== SMART CAMPUS MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Batch");
            System.out.println("2. Display Batches");
            System.out.println("3. Add Student to Batch");
            System.out.println("4. Display Students of Batch");
            System.out.println("5. Search Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Batch Analytics");
            System.out.println("8. Campus Analytics");
            System.out.println("9. Exit");

            System.out.print("\nEnter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String bname = sc.nextLine();

                    if (bname.isEmpty()) {

                        System.out.println("Batch Name Cannot Be Empty");

                        break;
                    }

                    c.addBatch(bname);

                    break;

                case 2:

                    c.displayBatches();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String batchName = sc.nextLine();

                    Batch b = c.searchBatch(batchName);

                    if (b == null) {

                        System.out.println("Batch Not Found");

                        break;
                    }

                    System.out.print("Enter Roll Number : ");

                    int roll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name : ");

                    String name = sc.nextLine();

                    if (name.isEmpty()) {

                        System.out.println("Name Cannot Be Empty");

                        break;
                    }

                    int[] marks = new int[6];

                    System.out.println("Enter Marks of 6 Subjects");

                    for (int i = 0; i < 6; i++) {

                        System.out.print("Subject " + (i + 1) + " : ");

                        marks[i] = sc.nextInt();

                        if (marks[i] < 0 || marks[i] > 100) {

                            System.out.println("Invalid Marks");

                            i--;
                        }
                    }

                    Student st = new Student(roll, name, marks);

                    b.addStudent(st);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String bn = sc.nextLine();

                    Batch bb = c.searchBatch(bn);

                    if (bb == null) {

                        System.out.println("Batch Not Found");
                    }

                    else {

                        bb.displayStudents();
                    }

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String sb = sc.nextLine();

                    Batch bs = c.searchBatch(sb);

                    if (bs == null) {

                        System.out.println("Batch Not Found");

                        break;
                    }

                    System.out.print("Enter Roll Number : ");

                    int sr = sc.nextInt();

                    sc.nextLine();

                    Student ss = (Student) bs.searchStudent(sr);

                    if (ss == null) {

                        System.out.println("Student Not Found");
                    }

                    else {

                        ss.displayStudent();
                    }

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String db = sc.nextLine();

                    Batch bd = c.searchBatch(db);

                    if (bd == null) {

                        System.out.println("Batch Not Found");

                        break;
                    }

                    System.out.print("Enter Roll Number : ");

                    int dr = sc.nextInt();

                    bd.deleteStudent(dr);

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Enter Batch Name : ");

                    String tb = sc.nextLine();

                    Batch bt = c.searchBatch(tb);

                    if (bt == null) {

                        System.out.println("Batch Not Found");
                    }

                    else {

                        bt.topper();
                    }

                    break;

                case 8:

                    c.campusAnalytics();

                    break;

                case 9:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}