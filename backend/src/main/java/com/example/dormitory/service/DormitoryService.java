package com.example.dormitory.service;

import com.example.dormitory.model.Dormitory;
import com.example.dormitory.model.LateOutRecord;
import com.example.dormitory.model.Repair;
import com.example.dormitory.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DormitoryService {

    private final List<Dormitory> dormitories = new ArrayList<>();
    private final List<Student> students = new ArrayList<>();
    private final List<Repair> repairs = new ArrayList<>();
    private final List<LateOutRecord> lateOutRecords = new ArrayList<>();

    private final AtomicLong dormId = new AtomicLong(3);
    private final AtomicLong studentId = new AtomicLong(3);
    private final AtomicLong repairId = new AtomicLong(2);
    private final AtomicLong recordId = new AtomicLong(1);

    public DormitoryService() {
        dormitories.add(new Dormitory(1L, "A栋", "101", 6));
        dormitories.add(new Dormitory(2L, "A栋", "102", 6));

        students.add(new Student(1L, "张三", "2024001", 1L));
        students.add(new Student(2L, "李四", "2024002", 1L));

        repairs.add(new Repair(1L, 2L, "空调不制冷", "待处理"));
    }

    public List<Dormitory> listDormitories() {
        return dormitories;
    }

    public Dormitory addDormitory(Dormitory dormitory) {
        dormitory.setId(dormId.getAndIncrement());
        dormitories.add(dormitory);
        return dormitory;
    }

    public boolean removeDormitory(Long id) {
        students.removeIf(s -> {
            if (id.equals(s.getDormitoryId())) {
                lateOutRecords.removeIf(r -> s.getId().equals(r.getStudentId()));
                return true;
            }
            return false;
        });
        repairs.removeIf(r -> id.equals(r.getDormitoryId()));
        return dormitories.removeIf(d -> id.equals(d.getId()));
    }

    public List<Student> listStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        student.setId(studentId.getAndIncrement());
        students.add(student);
        return student;
    }

    public boolean removeStudent(Long id) {
        lateOutRecords.removeIf(r -> id.equals(r.getStudentId()));
        return students.removeIf(s -> id.equals(s.getId()));
    }

    public List<Repair> listRepairs() {
        return repairs;
    }

    public Repair addRepair(Repair repair) {
        repair.setId(repairId.getAndIncrement());
        repair.setStatus("待处理");
        repairs.add(repair);
        return repair;
    }

    public boolean updateRepairStatus(Long id, String status) {
        for (Repair repair : repairs) {
            if (id.equals(repair.getId())) {
                repair.setStatus(status);
                return true;
            }
        }
        return false;
    }

    public List<LateOutRecord> listLateOutRecords() {
        return lateOutRecords;
    }

    public LateOutRecord addLateOutRecord(LateOutRecord record) {
        record.setId(recordId.getAndIncrement());
        if (record.getIsCleared() == null) {
            record.setIsCleared(false);
        }
        lateOutRecords.add(record);
        return record;
    }

    public boolean updateLateOutRecordClearStatus(Long id, Boolean isCleared) {
        for (LateOutRecord record : lateOutRecords) {
            if (id.equals(record.getId())) {
                record.setIsCleared(isCleared);
                return true;
            }
        }
        return false;
    }
}
