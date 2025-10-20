package br.edu.ifs.web1.todo.dto;

import br.edu.ifs.web1.todo.model.Tarefa;
import lombok.Value;

/**
 * DTO imutável — ideal para resposta de API.
 * Usa @Value para gerar: getters, equals, hashCode, toString e construtor.
 */
@Value
public class TarefaDTO {
    Long id;
    String titulo;
    String descricao;
    boolean concluida;

    // Conversão da entidade para DTO
    public static TarefaDTO fromEntity(Tarefa tarefa) {
        return new TarefaDTO(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.isConcluida()
        );
    }
}

