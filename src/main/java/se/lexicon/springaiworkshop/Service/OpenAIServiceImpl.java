package se.lexicon.springaiworkshop.Service;


import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;
import se.lexicon.springaiworkshop.DTO.TravelGuideResponse;
import se.lexicon.springaiworkshop.DTO.TravelParmeters;

@Service
public class OpenAIServiceImpl implements OpenAIService {

    private final OpenAiChatModel openAiChatModel;


    public OpenAIServiceImpl(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }


    @Override
    public String processSimpleChatQuery(String query) {
        if (query == null) {
            throw new IllegalArgumentException("Query cannot be null");
        }
        return openAiChatModel.call(query);
    }

    @Override
    public String generateTravelGuide(TravelParmeters params) {
        if (params == null) {
            throw new IllegalArgumentException("Query cannot be null");
        }

        // Define an AI role, tone, and behaviour
        SystemMessage systemMessage = SystemMessage.builder()
                .text("""
                        You are a professional travel assistant.
                        
                        Your role:
                        - Help users plan trips and explore destinations
                        - Provide clear, practical, and helpful travel advice
                        
                        Guidelines:
                        - Be friendly and concise
                        - Use bullet points or sections
                        - Suggest real-world recommendations
                        - If unsure, say: "I'm not sure about that"
                        """)
                .build();


        String userInput = String.format("""
                        Create a travel guide for:
                        
                        City: %s
                        Month: %s
                        Language: %s
                        Budget: %s
                        
                        Include:
                        1. Must-visit attractions
                        2. Local food recommendations
                        3. Useful phrases in the selected language
                        4. Budget travel tips
                        """,
                params.city(),
                params.month(),
                params.language(),
                params.budget());

        // Define tasks and goals
        UserMessage userMessage = UserMessage.builder()
                .text(userInput)
                .build();

        Prompt prompt = Prompt.builder()
                .messages(systemMessage, userMessage)
                .chatOptions(
                        ChatOptions.builder()
                                .model("gpt-4o")
                                .temperature(0.4)
                                .maxTokens(1500)
                                .build())
                .build();

        ChatResponse response = openAiChatModel.call(prompt);
        String content = response.getResult() != null
                ? response.getResult().getOutput().getText()
                : null;
        return (content != null && !content.isBlank())
                ? content
                : "Sorry, I couldn't generate a response at the moment.";
    }

    @Override
    public String generateTravelGuideNew(TravelParmeters params) {
        // todo: needs implementation
        return "";
    }

    @Override
    public TravelGuideResponse generateTravelGuideJson(TravelParmeters params) {
        // todo: needs implementation

        return null;
    }
}


