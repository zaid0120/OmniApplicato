package com.omniapplicato.jobdescription.api;

import java.util.List;

public record JobDescriptionAnalyzeResponse(
        String summary,
        List<String> topKeywords,
        List<String> inferredSkills
) {
}

