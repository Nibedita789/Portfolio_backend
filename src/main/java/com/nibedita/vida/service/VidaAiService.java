package com.nibedita.vida.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class VidaAiService {

    private static final Logger logger = LoggerFactory.getLogger(VidaAiService.class);

    private final String apiKey = System.getenv("MYVIDA_KEY");

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://generativelanguage.googleapis.com/v1beta")
            .build();

    public String generateResponse(String message) {

        if (message == null || message.isBlank()) {
            return "Please enter a message so I can help you.";
        }

        if (apiKey == null || apiKey.isBlank()) {
            logger.error("MYVIDA_KEY is missing.");
            return "Vida AI configuration is missing. Please try again later.";
        }

        try {
            Map<?, ?> response = restClient.post()
                    .uri("/models/gemini-3.5-flash-lite:generateContent")
                    .header("x-goog-api-key", apiKey.trim())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                            "systemInstruction", Map.of(
                                    "parts", List.of(Map.of(
                                            "text",
                                            """
                                                    You are Vida, Nibedita Mahanta's AI buddy.
                                                    You are helping visitors explore her portfolio.

                                                    About Nibedita:
                                                    - She completed MCA from Sikkim Manipal University.
                                                    - She completed BCA from Utkal University in 2022.
                                                    - Her technical skills include Java, SQL, Python,
                                                      networking and analytical tools.
                                                    - Her projects include an AI powered product
                                                      management project and an automated vulnerability
                                                      assessment simulation.

                                                    Answer politely, naturally and clearly.
                                                    Do not invent personal information or experience.
                                                    If you do not know something, say so honestly.

                                                    Formatting rules:
                                                    - Use clean standard Markdown.
                                                    - For bullet lists, use "- " followed by "**Label:** value" (never use "* **").
                                                    - Keep headings and paragraphs concise.
                                                    """))),
                            "contents", List.of(Map.of(
                                    "role", "user",
                                    "parts", List.of(Map.of("text", message))))))
                    .retrieve()
                    .body(Map.class);

            if (response != null) {
                Object candidates = response.get("candidates");

                if (candidates instanceof List<?> list && !list.isEmpty()) {
                    Object candidate = list.get(0);

                    if (candidate instanceof Map<?, ?> candidateMap) {
                        Object content = candidateMap.get("content");

                        if (content instanceof Map<?, ?> contentMap) {
                            Object parts = contentMap.get("parts");

                            if (parts instanceof List<?> partList) {
                                for (Object part : partList) {
                                    if (part instanceof Map<?, ?> partMap
                                            && partMap.get("text") != null) {
                                        return String.valueOf(partMap.get("text"));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            logger.error("Gemini response did not contain text.");
            return "Sorry, I could not generate a response. Please try again.";

        } catch (RestClientResponseException exception) {
            logger.error("Gemini API error {}: {}",
                    exception.getStatusCode(),
                    exception.getResponseBodyAsString());
            return "Sorry, Vida is temporarily unavailable. Please try again later.";

        } catch (RestClientException exception) {
            logger.error("Gemini API request failed", exception);
            return "Sorry, Vida is temporarily unavailable. Please try again later.";
        }
    }
}
