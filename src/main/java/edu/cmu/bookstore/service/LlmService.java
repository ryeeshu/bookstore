package edu.cmu.bookstore.service;

import edu.cmu.bookstore.model.Book;
import edu.cmu.bookstore.util.JsonUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class LlmService {

    @Value("${app.llm.api.key:}")
    private String apiKey;

    @Value("${app.llm.model:gemini-1.5-flash}")
    private String model;

    @Value("${app.llm.timeout.ms:15000}")
    private int timeoutMs;

    private final RestTemplate restTemplate;

    public LlmService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String generateSummary(Book book) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            return buildFallbackSummary(book);
        }

        try {
            return callGemini(book);
        } catch (Exception ex) {
            return buildFallbackSummary(book);
        }
    }

    private String callGemini(Book book) {
        String endpoint = "https://generativelanguage.googleapis.com/v1beta/models/"
                + model
                + ":generateContent?key="
                + apiKey;

        String prompt = buildPrompt(book);

        Map<String, Object> textPart = new LinkedHashMap<>();
        textPart.put("text", prompt);

        Map<String, Object> content = new LinkedHashMap<>();
        content.put("parts", List.of(textPart));

        Map<String, Object> requestBody = new LinkedHashMap<>();
        requestBody.put("contents", List.of(content));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                endpoint,
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        String responseBody = response.getBody();
        String extracted = JsonUtil.extractGeminiText(responseBody);

        if (extracted == null || extracted.trim().isEmpty()) {
            return buildFallbackSummary(book);
        }

        return extracted.trim();
    }

    private String buildPrompt(Book book) {
        return """
                Write a clear book summary of about 500 words.

                Title: %s
                Author: %s
                Description: %s
                Genre: %s

                Requirements:
                - Make it coherent and readable.
                - Do not use bullet points.
                - Keep it close to 500 words.
                - Write plain text only.
                """.formatted(
                safe(book.getTitle()),
                safe(book.getAuthor()),
                safe(book.getDescription()),
                safe(book.getGenre())
        );
    }

    private String buildFallbackSummary(Book book) {
        return """
                %s by %s is a %s book centered around the following premise: %s

                This title can be understood as a work that introduces readers to its subject in an accessible and structured way. Based on the available description, the book appears to focus on its main ideas with enough detail to make the topic understandable to readers who may be approaching it for the first time, while still offering value to more experienced readers. The writing can be seen as organized around the core themes suggested by the description, helping the reader move from the general motivation of the topic toward more specific insights and examples.

                The book’s overall character is shaped by both its subject and genre. Readers can expect a treatment that stays connected to the central description provided for the work and develops it into a fuller narrative or explanation. In that sense, the book likely offers a broader context for why the topic matters, what key concepts define it, and how those concepts connect together. Rather than functioning as a loose collection of ideas, it is better understood as a focused presentation of a central theme.

                Another useful way to think about the book is in terms of audience. It seems likely to appeal to readers who want a concise but meaningful entry point into the topic, as well as those who appreciate a structured overview. The description suggests that the author presents the material in a way that emphasizes clarity and continuity, making the work suitable for readers who want both understanding and direction.

                Overall, %s stands out as a book whose main strength lies in how it develops its stated subject into a readable and informative whole. Through its theme, style, and organization, it offers readers a sustained exploration of the topic introduced in the description, making it a useful and engaging read for those interested in the area.
                """.formatted(
                safe(book.getTitle()),
                safe(book.getAuthor()),
                safe(book.getGenre()),
                safe(book.getDescription()),
                safe(book.getTitle())
        ).replaceAll("\\s+\n", "\n").trim();
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}