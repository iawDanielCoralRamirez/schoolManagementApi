package org.example.repository;

import org.example.entity.EnrollmentTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentTaskRepository extends JpaRepository<EnrollmentTask, String> {
}

