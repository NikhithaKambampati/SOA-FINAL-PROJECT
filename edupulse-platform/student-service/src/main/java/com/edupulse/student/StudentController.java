package com.edupulse.student;
import java.util.List; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/students")
public class StudentController {
 private final StudentRepository repo; public StudentController(StudentRepository repo){this.repo=repo;}
 @GetMapping public List<Student> all(){return repo.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable("id") Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
 @PostMapping public Student create(@RequestBody Student s){if(s.getName()==null || s.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"name is required"); s.setName(s.getName().trim());return repo.save(s);}
 @PutMapping("/{id}") public Student update(@PathVariable("id") Long id,@RequestBody Student s){Student old=one(id);old.setName(s.getName());old.setStudentClass(s.getStudentClass());old.setSection(s.getSection());return repo.save(old);}
 @DeleteMapping("/{id}") public void delete(@PathVariable("id") Long id){repo.delete(one(id));}
}
