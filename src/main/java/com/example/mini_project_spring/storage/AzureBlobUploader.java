package com.example.mini_project_spring.storage;

import java.io.InputStream;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.azure.storage.blob.models.BlobHttpHeaders;

@Component
public class AzureBlobUploader {
	
	private final BlobContainerClient containerClient;

    public AzureBlobUploader(AzureStorageProps props) {
        BlobServiceClient serviceClient = new BlobServiceClientBuilder()
                .connectionString(props.getConnectionString())
                .buildClient();

        this.containerClient = serviceClient.getBlobContainerClient(props.getContainer());
        if (!this.containerClient.exists()) {
            this.containerClient.create();
        }
    }

    public UploadResult upload(MultipartFile file, String blobPath) {
        try (InputStream is = file.getInputStream()) {
            BlobClient blobClient = containerClient.getBlobClient(blobPath);

            blobClient.upload(is, file.getSize(), true);

            BlobHttpHeaders headers = new BlobHttpHeaders().setContentType(file.getContentType());
            blobClient.setHttpHeaders(headers);

            return new UploadResult(blobPath, blobClient.getBlobUrl());
        } catch (Exception e) {
            throw new RuntimeException("Azure Blob 업로드 실패", e);
        }
    }

    public void deleteIfExists(String blobPath) {
        try {
            BlobClient blobClient = containerClient.getBlobClient(blobPath);
            blobClient.deleteIfExists();
        } catch (Exception e) {
            throw new RuntimeException("Azure Blob 삭제 실패", e);
        }
    }

    public record UploadResult(String storagePath, String publicUrl) {}

}
