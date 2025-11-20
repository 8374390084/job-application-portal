package com.nagesh.jobapp.service;

import com.nagesh.jobapp.model.JobApplication;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface JobApplicationService {

    JobApplication save(JobApplication job);

    List<JobApplication> getAll();

    JobApplication getById(Long id);

    JobApplication update(Long id, JobApplication job);

    void delete(Long id);
    JobApplication saveWithFile(String name, String email, MultipartFile file) throws IOException;
   }

