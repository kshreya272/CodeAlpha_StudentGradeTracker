class Student {
    String name;
    int marks;
    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
    String calculateGrade() {
        if (marks == 100) {
            return "A+";
        } 
        else if (marks >= 93 && marks <= 99) {
            return "A";
        } 
        else if (marks >= 90 && marks <= 92) {
            return "A-";
        } 
        else if (marks >= 87 && marks <= 89) {
            return "B+";
        } 
        else if (marks >= 83 && marks <= 86) {
            return "B";
        } 
        else if (marks >= 80 && marks <= 82) {
            return "B-";
        } 
        else if (marks >= 77 && marks <= 79) {
            return "C+";
        } 
        else if (marks >= 73 && marks <= 76) {
            return "C";
        } 
        else if (marks >= 70 && marks <= 72) {
            return "C-";
        } 
        else if (marks >= 67 && marks <= 69) {
            return "D+";
        }
        else if (marks >= 65 && marks <= 66) {
            return "D";
        } 
        else {
            return "Fail";
        }
    }
    void displayStudent() {
        System.out.println("Student Name : " + name);
        System.out.println("Marks        : " + marks);
        System.out.println("Grade        : " + calculateGrade());
        System.out.println();
    }
}