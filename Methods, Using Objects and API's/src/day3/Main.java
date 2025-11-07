package day3;

public class Main {
    public static void main(String[] args) {
        Teacher mrSmith = new Teacher("Mr. Smith", "Math", 10);
        Student john = new Student("John", 85, 95.0);
        Student jane = new Student("Jane", 90, 98.0);
        Course mathCourse = new Course("Algebra", mrSmith);

        mathCourse.addStudent(jane);
        mathCourse.addStudent(john);
        mathCourse.startClass();

        mrSmith.assignGrade(jane, 90);
        mrSmith.assignGrade(john, 85);

        john.attendClass();
        jane.attendClass();

        mathCourse.printCourseRoster();
        
        john.graduate();
        jane.graduate();
    }
}
