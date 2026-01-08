package it.project.progettobackend.config;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class for Cloudinary integration.
 * <p>
 * This class configures the Cloudinary client bean used for image upload and management
 * operations. It reads credentials from application properties and creates a configured
 * Cloudinary instance that can be injected into other components.
 * </p>
 */
@Configuration
public class CloudinaryConfig {

    /**
     * The Cloudinary cloud name from application properties.
     */
    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    /**
     * The Cloudinary API key from application properties.
     */
    @Value("${cloudinary.api-key}")
    private String apiKey;

    /**
     * The Cloudinary API secret from application properties.
     */
    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    /**
     * Creates and configures a Cloudinary bean for image operations.
     * <p>
     * This method reads the Cloudinary credentials from application properties
     * and creates a configured Cloudinary instance that can be injected into
     * other components (like ImageService) for uploading and managing images.
     * </p>
     *
     * @return a configured Cloudinary instance ready for use
     */
    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", cloudName);
        config.put("api_key", apiKey);
        config.put("api_secret", apiSecret);
        return new Cloudinary(config);
    }
}