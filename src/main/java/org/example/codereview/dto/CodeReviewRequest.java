package org.example.codereview.dto;

import lombok.Data;

@Data
public class CodeReviewRequest {
    private String code;
    private String language;
}
