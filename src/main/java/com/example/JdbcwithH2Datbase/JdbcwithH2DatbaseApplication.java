package com.example.JdbcwithH2Datbase;

import com.example.JdbcwithH2Datbase.model.Student;
import com.example.JdbcwithH2Datbase.serv.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class JdbcwithH2DatbaseApplication {

	public static void main(String[] args) {
	ApplicationContext context = SpringApplication.run(JdbcwithH2DatbaseApplication.class, args);


	Student s = context.getBean(Student.class);
	s.setMarks(75);
	s.setName("Gautam");
	s.setRollNo(1);

		StudentService service = context.getBean(StudentService.class);
		service.addStudent(s);


	List<Student>students= service.getStudents();
		System.out.println(students);


	}

}
