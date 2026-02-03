package org.example.testservice.Repositories;

import org.example.testservice.entities.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestRepository extends JpaRepository<Test,Integer> {
    public Optional<Test> findByName(String name);
    public List<Test> findByCategory(String category);
}
