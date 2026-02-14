package com.analiz.analizci.service.git;

import org.eclipse.jgit.api.Git;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class GitCloneService {

    public Path cloneRepository(String repoUrl) {

        try {
            String folder = "repos/" + UUID.randomUUID();
            File directory = new File(folder);

            Git.cloneRepository()
                    .setURI(repoUrl)
                    .setDirectory(directory)
                    .call();

            return directory.toPath();

        } catch (Exception e) {
            throw new RuntimeException("Clone failed: " + e.getMessage());
        }
    }
}
