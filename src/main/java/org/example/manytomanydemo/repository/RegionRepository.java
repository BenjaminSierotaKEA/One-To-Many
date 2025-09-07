package org.example.manytomanydemo.repository;

import org.example.manytomanydemo.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegionRepository extends JpaRepository<Region, String> {

    List<Region> findRegionByNavn(String navn);
}
