class Student {

    int roll;
    String name;

    int[] marks = new int[6];

    int total;
    double average;
    String grade;

    Student(int roll, String name, int[] marks) {

        this.roll = roll;
        this.name = name;

        for (int i = 0; i < 6; i++) {

            this.marks[i] = marks[i];
        }

        calculateResult();
    }

    void calculateResult() {

        total = 0;

        for (int i = 0; i < 6; i++) {

            total += marks[i];
        }

        average = total / 6.0;

        if (average >= 90) {

            grade = "A+";
        }

        else if (average >= 75) {

            grade = "A";
        }

        else if (average >= 60) {

            grade = "B";
        }

        else if (average >= 40) {

            grade = "C";
        }

        else {

            grade = "Fail";
        }
    }

    void displayStudent() {

        System.out.println("Roll : " + roll);
        System.out.println("Name : " + name);

        System.out.print("Marks : ");

        for (int i = 0; i < 6; i++) {

            System.out.print(marks[i] + " ");
        }

        System.out.println();

        System.out.println("Total : " + total);
        System.out.println("Average : " + average);
        System.out.println("Grade : " + grade);
    }
}
