package br.recife.conecta.spatial.service;

import br.recife.conecta.spatial.domain.entity.Denuncia;
import br.recife.conecta.spatial.domain.event.DenunciaEvent;
import org.springframework.transaction.annotation.Transactional;
import br.recife.conecta.spatial.repository.DenunciaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeoProcessingService {
    
    private final DenunciaRepository denunciaRepository;
    private final GeometryFactory geometryFactory = new GeometryFactory();

    @Transactional
    public void processarDenuncia(DenunciaEvent event) {
        log.info("Processando denúncia geoespacial: {}", event.id());

        Point point = geometryFactory.createPoint(
            new Coordinate(event.longitude(), event.latitude())
        );
        point.setSRID(4326);

        Denuncia denuncia = new Denuncia();
        denuncia.setId(event.id());
        denuncia.setRelato(event.relato());
        denuncia.setBairro(event.bairro());
        denuncia.setLocalizacao(point);
        denuncia.setDataCriacao(event.dataCriacao());
        denuncia.setTipoViolencia(event.tipoViolencia());

        denunciaRepository.save(denuncia);
        log.info("Denúncia geoespacial processada e salva com sucesso: {}", event.id());
    }
}
