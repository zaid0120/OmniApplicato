package com.omniapplicato.jobdescription.api;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-descriptions")
public class JobDescriptionController {

    @PostMapping("/analyze")
    public ResponseEntity<JobDescriptionAnalyzeResponse> analyze(
            @Valid @RequestBody JobDescriptionAnalyzeRequest request
    ) {
        // Service implementation comes next commit; this is a contract-first stub.
        JobDescriptionAnalyzeResponse response = new JobDescriptionAnalyzeResponse(
                "Analysis stub created successfully",
                List.of("java", "spring boot", "rest api"),
                List.of("backend development", "testing", "communication")
        );

        return ResponseEntity.ok(response);
    }
}

