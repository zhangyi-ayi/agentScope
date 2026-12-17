import java.net.URI;
import java.net.http.HttpRequest;
import java.util.regex.Pattern;
import java.util.regex.Matcher;



public class ModelHttpDemo {
    public static void main(String[] args) {
        String requestBody = """
                {
                  "model": "mock-blog",
                  "temperature": 0.2,
                  "messages": [
                    {"role": "user", "content": "Suggest a title for a Java HTTP tutorial."}
                  ]
                }
                """;

        HttpRequest request = buildRequest(requestBody);
        System.out.println(request.method() + " " + request.uri());
        MockResponse response = mockSend(request);
        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());
        printUsage(response);
    }

    static HttpRequest buildRequest(String requestBody) {
        return HttpRequest.newBuilder(URI.create("https://blog.invalid/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();
    }

    // No network or inference: check the method and body length, then return a fixture.
    static MockResponse mockSend(HttpRequest request) {
        if (!request.method().equals("POST")) {
            return new MockResponse(405, "{\"error\":\"Expected POST\"}");
        }
        HttpRequest.BodyPublisher body = request.bodyPublisher().orElse(null);
        if (body == null || body.contentLength() == 0) {
            return new MockResponse(400, "{\"error\":\"Missing request body\"}");
        }
        return new MockResponse(200, """
                {
                  "choices": [{"message": {"role": "assistant", "content": "Your First Java HTTP Request"}}],
                  "usage": {"prompt_tokens": 18, "completion_tokens": 5, "total_tokens": 23}
                }
                """);
    }

    static void printUsage(MockResponse response) {
        if (response.statusCode() != 200) {
            return;
        }
        String body = response.body();
        System.out.println("Prompt tokens: " + extractNumber(body, "prompt_tokens"));
        System.out.println("Completion tokens: " + extractNumber(body, "completion_tokens"));
        System.out.println("Assistant content: " + extractString(body, "content"));
        System.out.println("Total tokens: " + extractNumber(body, "total_tokens"));
    }

    static String extractNumber(String json, String key) {
        Matcher m = Pattern.compile("\"" + key + "\"\\s*:\\s*(-?\\d+)").matcher(json);
        return m.find() ? m.group(1) : "(not found)";
    }

    static String extractString(String json, String key) {
        Matcher m = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]*)\"").matcher(json);
        return m.find() ? m.group(1) : "(not found)";
    }

    record MockResponse(int statusCode, String body) {
    }
}
