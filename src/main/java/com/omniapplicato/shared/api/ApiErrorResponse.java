package com.omniapplicato.shared.api;

import java.time.Instant;
import java.util.Map;

public record ApiErrorResponse(
        String message,
        int status,
        Instant timestamp,
        Map<String, String> fieldErrors
) {
}

