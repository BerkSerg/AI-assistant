package org.example.codereview.dto;

import lombok.Data;

@Data
public class CodeReviewResponse {
    private String feedBack;
    private boolean isClean;
}
