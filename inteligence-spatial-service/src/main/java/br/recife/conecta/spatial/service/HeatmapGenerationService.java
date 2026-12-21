package br.recife.conecta.spatial.service;

import br.recife.conecta.spatial.repository.DenunciaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class HeatmapGenerationService {
    
    private final DenunciaRepository denunciaRepository;

    public Map<String, Object> generateHeatmapByBairro(String bairro) {
        log.info("Gerando heatmap para bairro: {}", bairro);

        var denuncias = denunciaRepository.findByBairro(bairro);

        Map<String, Object> response = new HashMap<>();
        response.put("bairro", bairro);
        response.put("totalDenuncias", denuncias.size());
        response.put("features", denuncias);

        return response;
    }

    public Map<String, Object> generateCityWideHeatmap() {
        log.info("Gerando heatmap da Cidade");

        var denuncias = denunciaRepository.findAll();

        Map<String, Object> response = new HashMap<>();
        response.put("cidade", "Recife");
        response.put("totalDenuncias", denuncias.size());
        response.put("features", denuncias);

        return response;
    }
}
