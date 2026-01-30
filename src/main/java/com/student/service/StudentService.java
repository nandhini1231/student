package com.student.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.student.model.Student;
import com.student.repository.StudentRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;




@Service
@RequiredArgsConstructor
public class StudentService {

	@Autowired
   StudentRepo studentRepo;

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getStudentById(Integer id){
        Optional<Student> optionalStudent = studentRepo.findById(id);
        if(optionalStudent.isPresent()){
            return optionalStudent.get();
        }
        return null;
    }

    public Student saveStudent (Student student){
       // student.setCreatedAt(LocalDateTime.now());
        //student.setUpdatedAt(LocalDateTime.now());
        Student savedStudent = studentRepo.save(student);

        return savedStudent;
    }
    
    
    public List<Student> saveStudent (List<Student> students){
        
    	List<Student> savedStudents = studentRepo.saveAll(students);

        return savedStudents;
    }

    public Student updateStudent (Student student) {
        Optional<Student> existingStudent = studentRepo.findById(student.getId());
        //student.setCreatedAt(existingStudent.get().getCreatedAt());
        //student.setUpdatedAt(LocalDateTime.now());

       Student updatedStudent = studentRepo.save(student);

        return updatedStudent;
    }

    public void deleteStudentById (Integer id) {
        studentRepo.deleteById(id);
    }

}
