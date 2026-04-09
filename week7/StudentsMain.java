package week7;
import java.util.Scanner;

public class StudentsMain {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Scanner s1 = new Scanner(System.in);
        SearchStudents data = new SearchStudents();
        int amountStudent = 5;

        System.out.println("Input student data accordingly from smallest NIM");
        for (int i = 0; i < amountStudent; i++) {
            System.out.print("NIM\t:");
            int nim = s.nextInt();
            System.out.print("Name\t:");
            String name = s1.nextLine();
            System.out.print("Age\t:");
            int age = s.nextInt();
            System.out.print("GPA\t:");
            double gpa = s.nextDouble();

            Students std = new Students(nim, age, name, gpa);
            data.add(std);
        }

        System.out.println("Entire Student Data");
        data.display();

        System.out.print("Search student by NIM: ");
        int search = s.nextInt();
        int position = data.findSeqSearch(search);
        data.showPosition(search, position);
        data.showData(search, position);

        System.out.println("Using Binary Search");
        int positionBin = data.findBinarySearch(search, 0, amountStudent - 1);
        data.showPosition(search, positionBin);
        data.showData(search, positionBin);
    }

}