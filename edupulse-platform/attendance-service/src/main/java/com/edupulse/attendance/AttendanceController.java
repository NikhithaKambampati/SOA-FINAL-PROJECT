
package com.edupulse.attendance;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceRepository repo;
    private final RestTemplate restTemplate;

    public AttendanceController(AttendanceRepository repo) {
        this.repo = repo;
        this.restTemplate = new RestTemplate();
    }

    // Create attendance after checking the student
    @PostMapping
    public Attendance create(@RequestBody Attendance a) {

        if (a.getStudentId() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "studentId is required");
        }

        try {
            restTemplate.getForObject(
                "http://localhost:8081/students/" + a.getStudentId(),
                Map.class
            );
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Student ID does not exist or Student Service is unavailable"
            );
        }

        if (a.getDate() == null) {
            a.setDate(LocalDate.now());
        }

        if (a.getStatus() == null ||
            !(a.getStatus().equalsIgnoreCase("PRESENT") ||
              a.getStatus().equalsIgnoreCase("ABSENT"))) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "status must be PRESENT or ABSENT"
            );
        }

        a.setStatus(a.getStatus().toUpperCase());
        return repo.save(a);
    }

    // Get all attendance records
    @GetMapping
    public List<Attendance> all() {
        return repo.findAll();
    }

    // Get attendance records for one student
    @GetMapping("/student/{id}")
    public List<Attendance> byStudent(@PathVariable("id") Long id) {
        return repo.findByStudentId(id);
    }

    // Update an attendance record
    @PutMapping("/{id}")
    public Attendance update(
            @PathVariable("id") Long id,
            @RequestBody Attendance a) {

        Attendance old = repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Attendance record not found"));

        if (a.getDate() != null) {
            old.setDate(a.getDate());
        }

        if (a.getStatus() == null ||
            !(a.getStatus().equalsIgnoreCase("PRESENT") ||
              a.getStatus().equalsIgnoreCase("ABSENT"))) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "status must be PRESENT or ABSENT"
            );
        }

        old.setStatus(a.getStatus().toUpperCase());
        return repo.save(old);
    }

    // Delete an attendance record
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Attendance record not found");
        }
        repo.deleteById(id);
    }
}
