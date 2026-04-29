package dev.nunes.url_shortener.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ShortenUrlRequest {

    @NotBlank(message = "The original URL must not be null")
    @Pattern(
            regexp = "^(https?://).+",
            message = "The original URL must start with http:// or https://"
    )
    @Size(max = 2048, message = "The original URL must not exceed 2048 characters")
    private String originalUrl;
}
