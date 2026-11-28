
package com.edupulse.result;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/results")
public class ResultController {

    private final ResultRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();

    public ResultController(ResultRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Result create(@RequestBody Result r) {

        if (r.getStudentId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "studentId is required");
        }

        // Verify that the student exists
        try {
            restTemplate.getForObject(
                "http://localhost:8081/students/" + r.getStudentId(),
                Map.class
            );
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Student ID does not exist or Student Service is unavailable"
            );
        }

        if (r.getSubject() == null || r.getSubject().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "subject is required");
        }

        if (r.getMarks() == null ||
            r.getMarks() < 0 || r.getMarks() > 100) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "marks must be between 0 and 100");
        }

        return repo.save(r);
    }

    @GetMapping
    public List<Result> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Result one(@PathVariable("id") Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Result not found"));
    }

    @GetMapping("/student/{id}")
    public List<Result> byStudent(@PathVariable("id") Long id) {
        return repo.findByStudentId(id);
    }

    @GetMapping("/{id}/grade")
    public Map<String, Object> grade(@PathVariable("id") Long id) {
        Result r = one(id);
        return Map.of(
            "studentId", r.getStudentId(),
            "subject", r.getSubject(),
            "marks", r.getMarks(),
            "grade", r.getGrade()
        );
    }

    @PutMapping("/{id}")
    public Result update(
            @PathVariable("id") Long id,
            @RequestBody Result r) {

        Result old = one(id);

        if (r.getSubject() != null && !r.getSubject().isBlank()) {
            old.setSubject(r.getSubject());
        }

        if (r.getMarks() != null) {
            if (r.getMarks() < 0 || r.getMarks() > 100) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "marks must be between 0 and 100");
            }
            old.setMarks(r.getMarks());
        }

        return repo.save(old);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        repo.delete(one(id));
    }
}
