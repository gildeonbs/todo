package br.edu.ifs.web1.todo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tarefas")
@Data                     // Gera getters, setters, equals, hashCode, toString
@NoArgsConstructor         // Construtor sem argumentos
@AllArgsConstructor        // Construtor com todos os argumentos
@Builder
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private boolean concluida;

}
