package rnd.dev.datastructure.studentSort;

import java.util.Arrays;
import java.util.Comparator;

public class StudentRecord {
    private Student[] students;

    public StudentRecord(Student[] students) {
        this.students = students;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Student student : students) {
            stringBuilder.append("Student Information for Id: ")
                    .append(student.getId()).append("\n")
                    .append("name: ").
                    append(student.getName())
                    .append("\n")
                    .append("age: ")
                    .append(student.getAge())
                    .append("\n")
                    .append("cgpa: ")
                    .append(student.getCgpa())
                    .append("\n")
                    .append("\n");
        }
        return stringBuilder.toString();
    }

    public Student[] sortByAgeAscending() {
        Student[] newStudentArray = Arrays.copyOf(students, students.length);
        Arrays.sort(newStudentArray, Comparator.comparing(Student::getAge));
        return newStudentArray;
    }

    public Student[] sortByAgeDescending() {
        Student[] newStudentArray = Arrays.copyOf(students, students.length);
        Arrays.sort(newStudentArray, Comparator.comparing(Student::getAge).reversed());
        return newStudentArray;
    }

    public Student[] filterByHigherCgpa(double threshold) {
        return Arrays.stream(students)
                .filter(student -> student.getCgpa() < threshold)
                .toArray(Student[]::new);
    }

}
