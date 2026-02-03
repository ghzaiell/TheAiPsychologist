package org.example.aiservice.tools;

import lombok.AllArgsConstructor;
import org.example.aiservice.FeignLogic.TestDto;
import org.example.aiservice.FeignLogic.TestRestClient;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class McpTools {
    private TestRestClient testRestClient;

    @McpTool(
            name = "getTestsByCategory",
            description = "Recupere tous les tests d'une categorie specifique"
    )
    public List<TestDto> getTestsByCategory(
            @McpToolParam(
                    description = "Nom de la categorie du test",
                    required = true
            ) String category
    ) {
        return testRestClient.findByCategory(category);
    }
}
