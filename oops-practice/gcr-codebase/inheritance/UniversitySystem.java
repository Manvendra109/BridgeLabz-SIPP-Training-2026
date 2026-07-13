public class UniversitySystem {
    static class Person {
        private final String name;
        private final int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }

    static class Student extends Person {
        private final String studentId;
        private final double gpa;

        Student(String name, int age, String studentId, double gpa) {
            super(name, age);
            this.studentId = studentId;
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return super.toString() + ", Student{studentId='" + studentId + "', gpa=" + gpa + "}";
        }
    }

    static class GradStudent extends Student {
        private final String thesis;

        GradStudent(String name, int age, String studentId, double gpa, String thesis) {
            super(name, age, studentId, gpa);
            this.thesis = thesis;
        }

        @Override
        public String toString() {
            return super.toString() + ", GradStudent{thesis='" + thesis + "'}";
        }
    }

    public static void main(String[] args) {
        GradStudent gradStudent = new GradStudent("Aarav", 24, "STU101", 3.88, "Machine Learning for Campus Systems");
        Student studentView = gradStudent;
        Person personView = gradStudent;

        System.out.println(gradStudent);
        System.out.println("GradStudent is a Student: " + (gradStudent instanceof Student));
        System.out.println("GradStudent is a Person: " + (gradStudent instanceof Person));
        System.out.println("Student view: " + studentView);
        System.out.println("Person view: " + personView);
    }
}