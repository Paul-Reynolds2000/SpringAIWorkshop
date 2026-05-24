package se.lexicon.springaiworkshop.Service;

import jakarta.validation.constraints.NotNull;
import reactor.core.publisher.Flux;
import se.lexicon.springaiworkshop.DTO.TravelGuideResponse;
import se.lexicon.springaiworkshop.DTO.TravelParmeters;

public interface OpenAIService {
    String processSimpleChatQuery(String query);
    String generateTravelGuide(TravelParmeters travelParameters);

    String generateTravelGuideNew(TravelParmeters params);
    TravelGuideResponse generateTravelGuideJson(TravelParmeters params);


}
