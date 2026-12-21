package br.recife.conecta.spatial.kafka;

import br.recife.conecta.spatial.domain.event.DenunciaEvent;
import br.recife.conecta.spatial.service.GeoProcessingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DenunciaConsumer {

    private final GeoProcessingService geoProcessingService;
    private final ObjectMapper objectMapper;
    
    @KafkaListener(
        topics = "conexa.ingestion.denuncia.criada",
        groupId = "spatial-service",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeDenuncia(String message) {
        try {
            DenunciaEvent event = objectMapper.readValue(message, DenunciaEvent.class);
            log.info("Denúncia recebida: {}", event.id());

            geoProcessingService.processarDenuncia(event);

        } catch (Exception e) {
            log.error("Erro ao processar denúncia", e);
        }
    }
}
