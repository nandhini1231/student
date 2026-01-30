package com.student.controller;


import com.student.model.Student;
import com.student.service.StudentService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/student/v1")
@RequiredArgsConstructor
@Validated
public class StudentController{
	@Autowired
	StudentService studentService;
	
	@GetMapping("/")
	public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok().body(studentService.getAllStudents());
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id)
    {
        return ResponseEntity.ok().body(studentService.getStudentById(id));
    }
	
	@PostMapping("/")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student)
    {
        return ResponseEntity.ok().body(studentService.saveStudent(student));
    }
    
    
    @PostMapping("/saveall")
    public ResponseEntity<List<Student>> saveStudents(@RequestBody List<Student> students)
    {
    	 return ResponseEntity.ok().body(studentService.saveStudent(students));
    }
	
}