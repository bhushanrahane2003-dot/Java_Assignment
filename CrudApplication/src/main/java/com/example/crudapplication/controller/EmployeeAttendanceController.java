package com.example.crudapplication.controller;

import com.example.crudapplication.entity.EmployeeAttendance;
import com.example.crudapplication.service.EmployeeAttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API controller exposing CRUD endpoints for employee attendance records.
 */
@RestController
@RequestMapping("/api/attendance")
public class EmployeeAttendanceController {

    private final EmployeeAttendanceService attendanceService;

    public EmployeeAttendanceController(EmployeeAttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ResponseEntity<EmployeeAttendance> createAttendance(@Valid @RequestBody EmployeeAttendance attendance) {
        EmployeeAttendance created = attendanceService.createAttendance(attendance);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeAttendance>> getAllAttendance() {
        return ResponseEntity.ok(attendanceService.getAllAttendance());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeAttendance> getAttendanceById(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.getAttendanceById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeAttendance> updateAttendance(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeAttendance attendance) {
        return ResponseEntity.ok(attendanceService.updateAttendance(id, attendance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employee attendance record deleted successfully");
        response.put("attendanceId", id);
        return ResponseEntity.ok(response);
    }
}
