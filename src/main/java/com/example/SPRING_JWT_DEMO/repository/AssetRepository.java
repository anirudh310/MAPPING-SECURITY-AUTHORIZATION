package com.example.SPRING_JWT_DEMO.repository;
import com.example.SPRING_JWT_DEMO.Entity.Asset;
import com.example.SPRING_JWT_DEMO.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset,Long> {
  List<Asset> findByAssetName(String assetName);

}
