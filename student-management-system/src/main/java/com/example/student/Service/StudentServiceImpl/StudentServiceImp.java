package com.example.student.Service.StudentServiceImpl;

import com.example.student.Service.StudentService;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository1;
@Service
public class StudentServiceImp implements StudentService {

    private StudentRepository1 studentRepository;

    public StudentServiceImp(StudentRepository1 studentRepository1) {
        super();
        this.studentRepository= studentRepository1;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).get();
    }

    @Override
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudentById(Long id) {
        studentRepository.deleteById(id);
    }
}