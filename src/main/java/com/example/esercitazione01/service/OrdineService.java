package com.example.esercitazione01.service;

import com.example.esercitazione01.exception.OrdineNotFoundException;
import com.example.esercitazione01.exception.TransizioneNonConsentitaException;
import com.example.esercitazione01.repository.OrdineRepository;
import com.example.esercitazione01.repository.model.OrdineEntity;
import com.example.esercitazione01.repository.model.StatoOrdine;
import com.example.esercitazione01.service.dto.StatisticaStatoDTO;
import com.example.esercitazione01.service.dto.request.OrdineRequestDTO;
import com.example.esercitazione01.service.dto.response.OrdineResponseDTO;
import com.example.esercitazione01.service.mapper.OrdineMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrdineService {
    private final OrdineRepository repository;
    private final OrdineMapper mapper;

    public OrdineResponseDTO creaOrdine(OrdineRequestDTO requestDTO) {
        log.info("Creazione nuovo ordine per il cliente: {} {}", requestDTO.getNomeCliente(), requestDTO.getCognomeCliente());

        OrdineEntity entity = mapper.toEntity(requestDTO);

        entity.setCodiceOrdine("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        entity.setDataOrdine(LocalDateTime.now());
        entity.setStato(StatoOrdine.RICEVUTO);

        double totale = requestDTO.getPrezzoUnitario() * requestDTO.getQuantita();
        entity.setTotale(totale);

        OrdineEntity savedEntity = repository.save(entity);
        log.info("Ordine creato con successo. ID: {}, Codice: {}", savedEntity.getId(), savedEntity.getCodiceOrdine());

        return mapper.toDto(savedEntity);
    }

    public OrdineResponseDTO getOrdineById(Long id) {
        log.info("Ricerca ordine con ID: {}", id);
        OrdineEntity entity = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Ordine non trovato con ID: {}", id);
                    return new OrdineNotFoundException("L'ordine con ID " + id + " non è stato trovato.");
                });
        return mapper.toDto(entity);
    }

    public List<OrdineResponseDTO> getOrdini(StatoOrdine stato) {
        log.info("Ricerca ordini con filtro stato: {}", stato != null ? stato : "NESSUN FILTRO");

        List<OrdineEntity> ordini = (stato == null) ? repository.findAll() : repository.findByStato(stato);

        log.info("Trovati {} ordini", ordini.size());

        return ordini.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public OrdineResponseDTO aggiornaStatoOrdine(Long id, String nuovoStatoStr) {
        log.info("Richiesta aggiornamento stato per ordine ID: {} a nuovo stato: {}", id, nuovoStatoStr);

        OrdineEntity entity = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Impossibile aggiornare. Ordine non trovato con ID: {}", id);
                    return new OrdineNotFoundException("L'ordine con ID " + id + " non è stato trovato.");
                });

        StatoOrdine nuovoStato = StatoOrdine.fromString(nuovoStatoStr);
        if (nuovoStato == null) {
            log.error("Stato in input non valido: {}", nuovoStatoStr);
            throw new TransizioneNonConsentitaException("Lo stato '" + nuovoStatoStr + "' non è un valore valido.");
        }

        if (!entity.getStato().canTransitionTo(nuovoStato)) {
            log.error("Transizione di stato non consentita. Da {} a {}", entity.getStato(), nuovoStato);
            throw new TransizioneNonConsentitaException(
                    String.format("Non è possibile passare dallo stato %s allo stato %s", entity.getStato().getDescrizione(), nuovoStato.getDescrizione())
            );
        }

        entity.setStato(nuovoStato);
        OrdineEntity savedEntity = repository.save(entity);

        log.info("Stato dell'ordine ID: {} aggiornato con successo a {}", id, nuovoStato);
        return mapper.toDto(savedEntity);
    }

    public List<StatisticaStatoDTO> getStatisticheStato() {
        log.info("Recupero statistiche ordini raggruppate per stato");
        return repository.countOrdiniByStato();
    }
}
