package rnd.dev.datastructure.studentSort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StudentMain {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Alice", 21, 2.0);
        Student s2 = new Student(2, "Bob", 22, 3.5);
        Student s3 = new Student(3, "Charlie", 20, 2.9);
        Student s4 = new Student(4, "Diana", 23, 2.6);
        Student s5 = new Student(5, "Ethan", 22, 3.7);

        Student[] students = {s1, s2, s3, s4, s5};

        StudentRecord studentRecord = new StudentRecord(students);

        // System.out.println(studentRecord.toString());

        //System.out.println("After sorting by age:");
        //Student[] sorted = studentRecord.sortByAgeDescending();
        //Student[] sorted = studentRecord.sortByAgeAscending();

        // Print sorted students
//        for (Student student : sorted) {
//            System.out.println(student.getName() + " - " + student.getAge());
//        }

//        Student[] studentsWithHigherCgpa = studentRecord.filterByHigherCgpa(3.0);
//        System.out.println();
//        for (Student student : studentsWithHigherCgpa) {
//            System.out.println(student.toString());
//        }

        List<Student> studentList = Arrays.asList(s1, s2, s3, s4, s5);
        List<Student> ageList = studentList.stream()
                .sorted(Comparator.comparing(Student::getAge).reversed())
                .collect(Collectors.toList());

        System.out.println("age list " + ageList);
    }
}

