package com.nagesh.jobapp.service;

import com.nagesh.jobapp.model.JobApplication;
import com.nagesh.jobapp.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repo;

    private final Path uploadDir;

    public JobApplicationServiceImpl(JobApplicationRepository repo,
                                     @Value("${file.upload-dir:uploads}") String uploadDir)
            throws IOException {

        this.repo = repo;

        // Prepare uploads folder
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(this.uploadDir); // create folder if missing
    }

    @Override
    public JobApplication save(JobApplication job) {
        return repo.save(job);
    }

    @Override
    public List<JobApplication> getAll() {
        return repo.findAll();
    }

    @Override
    public JobApplication getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public JobApplication update(Long id, JobApplication job) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(job.getName());
                    existing.setEmail(job.getEmail());
                    existing.setResumeUrl(job.getResumeUrl());
                    return repo.save(existing);
                })
                .orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // ⭐ FILE UPLOAD IMPLEMENTATION ⭐
    @Override
    public JobApplication saveWithFile(String name, String email, MultipartFile file)
            throws IOException {

        // Generate safe filename
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        fileName = fileName.replaceAll("\\s+", "_"); // remove spaces

        // Save file to uploads/ folder
        Path target = uploadDir.resolve(fileName);
        Files.copy(file.getInputStream(), target);

        // Save application details in DB
        JobApplication job = new JobApplication();
        job.setName(name);
        job.setEmail(email);
        job.setResumeUrl(fileName);

        return repo.save(job);
    }
}
