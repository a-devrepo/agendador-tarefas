package com.nca.agendadortarefas.infrastructure.repositories;

import com.nca.agendadortarefas.infrastructure.entities.TarefaEntity;
import com.nca.agendadortarefas.infrastructure.enums.StatusNotificacao;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TarefaRepository extends MongoRepository<TarefaEntity, String> {

    List<TarefaEntity> findByDataEventoBetweenAndStatus(LocalDateTime dataInicial
            , LocalDateTime dataFinal, StatusNotificacao status);

    List<TarefaEntity> findByEmailUsuario(String email);
}
