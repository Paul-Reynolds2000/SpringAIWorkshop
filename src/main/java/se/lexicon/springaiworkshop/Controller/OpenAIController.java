package se.lexicon.springaiworkshop.Controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import se.lexicon.springaiworkshop.DTO.TravelParmeters;
import se.lexicon.springaiworkshop.Service.OpenAIService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
@Validated


public class OpenAIController {
    private final OpenAIService openAIService;

    @GetMapping("/chat")
    public String processChatQuery(@RequestParam @NotNull(message = "query should not be null!") String query) {
        System.out.println("question = " + query);
        return openAIService.processSimpleChatQuery(query);
    }

    @PostMapping("/travel-guide/json")
    public String generateTravelGuideJson(@RequestBody @Valid TravelParmeters params) {
        return openAIService.generateTravelGuide(params);
    }
}
