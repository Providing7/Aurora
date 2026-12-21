package br.recife.conecta.spatial.repository;

import br.recife.conecta.spatial.domain.entity.Denuncia;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

public interface DenunciaRepository extends JpaRepository<Denuncia, UUID> {
    
    @Query(value = """
        SELECT * FROM denuncia d 
        WHERE ST_DWithin(
            d.geom::geography, 
            ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography,
            :radiusEmMetros
        )
    """, nativeQuery = true)
    List<Denuncia> findByProximidade(@Param("longitude") Double longitude,
                                     @Param("latitude") Double latitude, 
                                     @Param("radiusEmMetros") Double radiusEmMetros);
    List<Denuncia> findByBairro(String bairro);
}
