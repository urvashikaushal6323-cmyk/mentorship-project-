class Batch {

    String bname;

    Student[] s = new Student[100];

    int count = 0;

    Batch(String bname) {

        this.bname = bname;
    }

    void addStudent(Student st) {

        for (int i = 0; i < count; i++) {

            if (s[i].roll == st.roll) {

                System.out.println("Duplicate Roll Number");

                return;
            }
        }

        s[count] = st;

        count++;

        System.out.println("Student Added");
    }

    void displayStudents() {

        if (count == 0) {

            System.out.println("No Students");

            return;
        }

        for (int i = 0; i < count; i++) {

            s[i].displayStudent();
        }
    }

    Student searchStudent(int roll) {

        for (int i = 0; i < count; i++) {

            if (s[i].roll == roll) {

                return s[i];
            }
        }

        return null;
    }

    void deleteStudent(int roll) {

        int found = -1;

        for (int i = 0; i < count; i++) {

            if (s[i].roll == roll) {

                found = i;

                break;
            }
        }

        if (found == -1) {

            System.out.println("Student Not Found");

            return;
        }

        for (int i = found; i < count - 1; i++) {

            s[i] = s[i + 1];
        }

        count--;

        System.out.println("Student Deleted");
    }

    void topper() {

        if (count == 0) {

            System.out.println("No Students");

            return;
        }

        Student top = s[0];

        for (int i = 1; i < count; i++) {

            if (s[i].total > top.total) {

                top = s[i];
            }
        }

        System.out.println("Topper : " + top.name);
        System.out.println("Marks : " + top.total);
    }
}