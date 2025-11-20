package com.nagesh.jobapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.nagesh.jobapp.model.JobApplication;
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

}
