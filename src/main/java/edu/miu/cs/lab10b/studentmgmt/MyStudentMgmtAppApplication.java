package edu.miu.cs.lab10b.studentmgmt;

import edu.miu.cs.lab10b.studentmgmt.model.Classroom;
import edu.miu.cs.lab10b.studentmgmt.model.Course;
import edu.miu.cs.lab10b.studentmgmt.model.Student;
import edu.miu.cs.lab10b.studentmgmt.model.Transcript;
import edu.miu.cs.lab10b.studentmgmt.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class MyStudentMgmtAppApplication implements CommandLineRunner {

    private final StudentRepository studentRepository;

    @Autowired
    public MyStudentMgmtAppApplication(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyStudentMgmtAppApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // Không dùng ID hardcode — để DB tự sinh ID qua @GeneratedValue
        Student student = new Student(
                "000-61-0001",
                "Anna",
                "Lynn",
                "Smith",
                3.45,
                LocalDate.of(2019, 5, 24)
        );

        Transcript transcript = new Transcript("BS Computer Science");

        Classroom classroom = new Classroom("McLaughlin building", "M105");

        Course course = new Course("CS401", "Modern Programming Practices");

        student.setTranscript(transcript);
        student.setClassroom(classroom);
        student.addCourse(course);

        saveStudent(student);
    }

    public void saveStudent(Student student) {
        Student savedStudent = studentRepository.save(student);
        System.out.println("Saved student: " + savedStudent);
    }
}