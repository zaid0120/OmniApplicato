package com.omniapplicato.jobdescription.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JobDescriptionAnalyzeRequest(
        @NotBlank(message = "jobDescriptionText is required")
        @Size(min = 50, message = "jobDescriptionText must be at least 50 characters")
        String jobDescriptionText
) {
}

