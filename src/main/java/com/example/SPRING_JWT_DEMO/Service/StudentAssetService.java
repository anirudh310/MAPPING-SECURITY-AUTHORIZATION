package com.example.SPRING_JWT_DEMO.Service;

import com.example.SPRING_JWT_DEMO.Entity.Asset;
import com.example.SPRING_JWT_DEMO.Entity.Student;
import com.example.SPRING_JWT_DEMO.dto.StudentDto;
import com.example.SPRING_JWT_DEMO.repository.AssetRepository;
import com.example.SPRING_JWT_DEMO.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentAssetService {

    private final StudentRepository studentRepo;
    private final AssetRepository assetRepo;

    public StudentAssetService(StudentRepository studentRepo, AssetRepository assetRepo) {
        this.studentRepo = studentRepo;
        this.assetRepo = assetRepo;
    }

    public Student createStudent(Student s) {
        return studentRepo.save(s);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    public Map<String,Integer> countAssetByType()
    {
        List<Asset> assets = assetRepo.findAll();
        Map<String,Integer> assetCount = new HashMap<>();
        for(Asset asset:assets){
            assetCount.put(asset.getAssetName(),assetCount.getOrDefault(asset.getAssetName(),0)+1);
        }
        return assetCount;
    }
//    public StudentDto displayStudentByAssetId(Long id)
//    {
//        Asset asset = assetRepo.findById(id).orElseThrow((() -> new RuntimeException("Asset not found with id "+id)));
//        Student student = asset.getStudent();
//        if(student == null)
//        {
//            throw new RuntimeException("No student is assigned to assetId" +id);
//        }
//      StudentDto studentDto = new StudentDto();
//        studentDto.s
//
//    }

    public Asset assignAssetToStudent(Long studentId, Asset asset) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        asset.setStudent(student);
        return assetRepo.save(asset);
    }
}
