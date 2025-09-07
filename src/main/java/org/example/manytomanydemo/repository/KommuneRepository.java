package org.example.manytomanydemo.repository;

import org.example.manytomanydemo.model.Kommune;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KommuneRepository extends JpaRepository<Kommune, String> {
}
