package org.example.testservice.Repositories;

import org.example.testservice.entities.TestTermine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestTermineRepository extends JpaRepository<TestTermine,Integer> {
    public Optional<TestTermine> findTestTermineByUserId(Integer userId);
}
