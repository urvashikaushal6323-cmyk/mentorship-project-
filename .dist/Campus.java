class Campus {

    Batch[] b = new Batch[50];

    int count = 0;

    void addBatch(String name) {

        for (int i = 0; i < count; i++) {

            if (b[i].bname.equalsIgnoreCase(name)) {

                System.out.println("Batch Already Exists");

                return;
            }
        }

        b[count] = new Batch(name);

        count++;

        System.out.println("Batch Added Successfully");
    }

    void displayBatches() {

        if (count == 0) {

            System.out.println("No Batches Available");

            return;
        }

        System.out.println("\n===== ALL BATCHES =====");

        for (int i = 0; i < count; i++) {

            System.out.println((i + 1) + ". " + b[i].bname);
        }
    }

    Batch searchBatch(String name) {

        for (int i = 0; i < count; i++) {

            if (b[i].bname.equalsIgnoreCase(name)) {

                return b[i];
            }
        }

        return null;
    }

    void campusAnalytics() {

        if (count == 0) {

            System.out.println("No Batches Available");

            return;
        }

        int totalStudents = 0;

        Batch bestBatch = b[0];

        Student overallTopper = null;

        for (int i = 0; i < count; i++) {

            totalStudents += b[i].count;

            if (b[i].count > bestBatch.count) {

                bestBatch = b[i];
            }

            for (int j = 0; j < b[i].count; j++) {
                Student student = ((Student[]) b[i].s)[j];

                if (overallTopper == null || student.total > overallTopper.total) {
                    overallTopper = student;
                }
            }
        }

        System.out.println("\n===== CAMPUS ANALYTICS =====");

        System.out.println("Total Batches : " + count);

        System.out.println("Total Students : " + totalStudents);

        System.out.println("Best Batch : " + bestBatch.bname);

        if (overallTopper != null) {

            System.out.println("Overall Topper : " + overallTopper.name);

            System.out.println("Topper Marks : " + overallTopper.total);
        }
    }
}