package edu.cmu.bookstore.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtil {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtil() {
    }

    public static String extractGeminiText(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }

        try {
            JsonNode root = OBJECT_MAPPER.readTree(json);
            JsonNode candidates = root.path("candidates");

            if (!candidates.isArray() || candidates.isEmpty()) {
                return null;
            }

            JsonNode firstCandidate = candidates.get(0);
            JsonNode parts = firstCandidate.path("content").path("parts");

            if (!parts.isArray() || parts.isEmpty()) {
                return null;
            }

            JsonNode firstPart = parts.get(0);
            JsonNode textNode = firstPart.path("text");

            if (textNode.isMissingNode() || textNode.isNull()) {
                return null;
            }

            return textNode.asText();
        } catch (Exception ex) {
            return null;
        }
    }
}