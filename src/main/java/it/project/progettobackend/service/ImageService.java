package it.project.progettobackend.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * Service class for handling image upload operations via Cloudinary.
 * <p>
 * This service provides functionality to upload images to Cloudinary cloud storage
 * and retrieve their public URLs for storage in the database.
 * </p>
 */
@Service
public class ImageService {

    private final Cloudinary cloudinary;

    /**
     * Constructs an ImageService with the required Cloudinary dependency.
     *
     * @param cloudinary the configured Cloudinary client
     */
    public ImageService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    /**
     * Uploads an image file to Cloudinary and returns its URL.
     * <p>
     * Converts the MultipartFile to bytes and uploads it to Cloudinary using
     * the configured credentials. Returns the public URL of the uploaded image
     * which can be stored in the database and used to display the image.
     * </p>
     *
     * @param file the image file to upload (MultipartFile from HTTP request)
     * @return the public URL of the uploaded image
     * @throws RuntimeException if an error occurs during upload (wraps IOException)
     */
    public String uploadImage(MultipartFile file) {
        try {

            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());


            return (String) uploadResult.get("url");

        } catch (IOException e) {
            throw new RuntimeException("Errore durante il caricamento dell'immagine: " + e.getMessage());
        }
    }
}