package org.example.codereview.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.example.codereview.dto.CodeReviewRequest;
import org.example.codereview.dto.CodeReviewResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log
public class CodeReviewService {
    private final OllamaService ollamaService;

    @Value("${ollama.prompt.seniorJavaDeveloper}")
    String javaDeveloperPrompt;
    @Value("${ollama.prompt.simpletest}")
    String simpleTest;



    public CodeReviewResponse review(CodeReviewRequest request) {
        String prompt = simpleTest.formatted(request.getLanguage(), request.getCode());
        log.info(prompt);
        String feedBack = ollamaService.generate(prompt);
        log.info(feedBack);
        CodeReviewResponse response = new CodeReviewResponse();
        response.setFeedBack(feedBack);
        response.setClean(feedBack.contains("clean") || feedBack.contains("good"));

        return response;
    }

 }
