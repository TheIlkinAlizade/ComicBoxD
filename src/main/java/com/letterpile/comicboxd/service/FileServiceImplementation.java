package com.letterpile.comicboxd.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileServiceImplementation implements FileService {

    @Override
    public String uploadFile(String path, MultipartFile file) throws IOException {

        String originalName = file.getOriginalFilename();
        String baseName = originalName.contains(".")
                ? originalName.substring(0, originalName.lastIndexOf("."))
                : originalName;

        String extension = originalName.contains(".")
                ? originalName.substring(originalName.lastIndexOf("."))
                : "";

        File dir = new File(path);
        if (!dir.exists()) dir.mkdirs();

        String finalName = originalName;
        File destination = new File(path + File.separator + finalName);

        int counter = 1;
        while (destination.exists()) {
            finalName = baseName + "_" + String.format("%03d", counter) + extension;
            destination = new File(path + File.separator + finalName);
            counter++;
        }

        // save file
        Files.copy(file.getInputStream(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);

        return finalName;
    }


    @Override
    public InputStream getResourceFile(String path, String filename) throws FileNotFoundException {
        String filePath = path + File.separator + filename;
        return new FileInputStream(filePath);
    }
}
