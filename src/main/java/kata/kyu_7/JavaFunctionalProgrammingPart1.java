package kata.kyu_7;

import java.util.function.Function;

public class JavaFunctionalProgrammingPart1 {
    public static void main(String[] args) {
        System.out.println(FunctionalProgramming.f.apply(new Student("John", "Smith", "js123")));
    }

    public class FunctionalProgramming {
        public static Function<Student, Boolean> f =
                student -> student.getFullName().equals("John Smith")
                        && student.studentNumber.equals("js123");
    }

    public static class Student {
        private final String firstName;
        private final String lastName;
        public final String studentNumber;

        public Student(String firstName, String lastName, String studentNumber) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.studentNumber = studentNumber;
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }
        public String getCommaName() {
            return lastName + ", " + firstName;
        }
    }

}
