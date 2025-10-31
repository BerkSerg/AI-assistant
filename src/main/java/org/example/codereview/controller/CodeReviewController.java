package org.example.codereview.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.example.codereview.dto.CodeReviewRequest;
import org.example.codereview.dto.CodeReviewResponse;
import org.example.codereview.service.CodeReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/review")
@Log
public class CodeReviewController {

    private final CodeReviewService codeReviewer;

    @PostMapping
    public ResponseEntity<CodeReviewResponse> doReview(@RequestBody CodeReviewRequest request){
        return ResponseEntity.ok(codeReviewer.review(request));
    }

}
