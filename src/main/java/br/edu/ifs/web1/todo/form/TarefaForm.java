package br.edu.ifs.web1.todo.form;

import br.edu.ifs.web1.todo.model.Tarefa;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarefaForm {

    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa toEntity() {
        return Tarefa.builder()
                .titulo(titulo)
                .descricao(descricao)
                .concluida(concluida)
                .build();
    }
}
