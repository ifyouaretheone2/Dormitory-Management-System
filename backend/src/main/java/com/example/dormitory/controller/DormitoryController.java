package com.example.dormitory.controller;

import com.example.dormitory.model.Dormitory;
import com.example.dormitory.model.LateOutRecord;
import com.example.dormitory.model.Repair;
import com.example.dormitory.model.Student;
import com.example.dormitory.service.DormitoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DormitoryController {

    private final DormitoryService dormitoryService;

    public DormitoryController(DormitoryService dormitoryService) {
        this.dormitoryService = dormitoryService;
    }

    @GetMapping("/dormitories")
    public List<Dormitory> listDormitories() {
        return dormitoryService.listDormitories();
    }

    @PostMapping("/dormitories")
    public Dormitory addDormitory(@RequestBody Dormitory dormitory) {
        return dormitoryService.addDormitory(dormitory);
    }

    @DeleteMapping("/dormitories/{id}")
    public ResponseEntity<Void> removeDormitory(@PathVariable Long id) {
        return dormitoryService.removeDormitory(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/students")
    public List<Student> listStudents() {
        return dormitoryService.listStudents();
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return dormitoryService.addStudent(student);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> removeStudent(@PathVariable Long id) {
        return dormitoryService.removeStudent(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/repairs")
    public List<Repair> listRepairs() {
        return dormitoryService.listRepairs();
    }

    @PostMapping("/repairs")
    public Repair addRepair(@RequestBody Repair repair) {
        return dormitoryService.addRepair(repair);
    }

    @PatchMapping("/repairs/{id}")
    public ResponseEntity<Void> updateRepairStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        String status = payload.getOrDefault("status", "待处理");
        return dormitoryService.updateRepairStatus(id, status)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/late-out-records")
    public List<LateOutRecord> listLateOutRecords() {
        return dormitoryService.listLateOutRecords();
    }

    @PostMapping("/late-out-records")
    public LateOutRecord addLateOutRecord(@RequestBody LateOutRecord record) {
        return dormitoryService.addLateOutRecord(record);
    }

    @PatchMapping("/late-out-records/{id}")
    public ResponseEntity<Void> updateLateOutRecordClearStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> payload) {
        Boolean isCleared = payload.getOrDefault("isCleared", false);
        return dormitoryService.updateLateOutRecordClearStatus(id, isCleared)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
