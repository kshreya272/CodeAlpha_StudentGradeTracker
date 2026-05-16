import java.io.*;
class Main {
    public static void main(String a[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Student[] students = new Student[100];
        int count = 0;
        int choice;
        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Generate Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(br.readLine());
            switch (choice) {
                case 1:
                    if (count < students.length) {
                        System.out.print("Enter Student Name: ");
                        String name = br.readLine();
                        System.out.print("Enter Marks: ");
                        int marks = Integer.parseInt(br.readLine());
                        students[count] = new Student(name, marks);
                        count++;
                        System.out.println("Student Added Successfully!");
                    } 
                    else {
                        System.out.println("Student limit reached!");
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("No student records found.");
                    } 
                    else {
                        System.out.println("\n--- Student Records ---");
                        for (int i = 0; i < count; i++) {
                            students[i].displayStudent();
                        }
                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("No data available.");
                    } 
                    else {
                        int total = 0;
                        int highest = students[0].marks;
                        int lowest = students[0].marks;
                        for (int i = 0; i < count; i++) {
                            total += students[i].marks;
                            if (students[i].marks > highest) {
                                highest = students[i].marks;
                            }
                            if (students[i].marks < lowest) {
                                lowest = students[i].marks;
                            }
                        }
                        double average = (double) total / count;
                        System.out.println("\n===== Report =====");
                        System.out.println("Total Students : " + count);
                        System.out.println("Average Marks  : " + average);
                        System.out.println("Highest Marks  : " + highest);
                        System.out.println("Lowest Marks   : " + lowest);
                    }
                    break;
                case 4:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } 
        while (choice != 4);
    }
}