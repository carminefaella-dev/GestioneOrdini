package com.example.gestioneOrdini.repository;

import com.example.gestioneOrdini.repository.model.OrdineEntity;
import com.example.gestioneOrdini.repository.model.StatoOrdine;
import com.example.gestioneOrdini.service.dto.StatisticaStatoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrdineRepository extends JpaRepository<OrdineEntity, Long> {
    List<OrdineEntity> findByStato(StatoOrdine stato);

    @Query("SELECT new com.example.gestioneOrdini.service.dto.StatisticaStatoDTO(o.stato, COUNT(o)) FROM OrdineEntity o GROUP BY o.stato")
    List<StatisticaStatoDTO> countOrdiniByStato();
}
