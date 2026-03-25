package com.application.demo.services;

import com.application.demo.model.ComplaintRequest;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private final ChatLanguageModel chatLanguageModel;

    public DemoService(ChatLanguageModel chatLanguageModel) {
        this.chatLanguageModel = chatLanguageModel;
    }

    public String draftComplaint(ComplaintRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("Request body is missing");
        }

        String issue = safeTrim(request.getIssue());
        String tone = safeTrim(request.getTone());
        String format = safeTrim(request.getFormat());

        if (issue.isEmpty()) {
            throw new IllegalArgumentException("Issue must not be empty");
        }

        if (tone.isEmpty()) {
            tone = "professional";
        }

        if (format.isEmpty()) {
            format = "email";
        }

        String prompt = """
                You are a complaint drafting assistant.

                Convert the user's rough complaint into a professional complaint.

                Return the output in exactly this format:
                Subject: <write subject here>
                Message: <write full complaint message here>

                Rules:
                - Keep language simple and clear.
                - Match the requested tone.
                - If format is email, write proper email content.
                - If format is whatsapp or short, keep it concise.
                - Do not add any extra headings except Subject and Message.

                User details:
                Issue: %s
                Tone: %s
                Format: %s
                """.formatted(issue, tone, format);

        String p1 = request.getTone()+request.getIssue()+request.getFormat().toString();

        return chatLanguageModel.generate(prompt);
    }

    private String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }
}