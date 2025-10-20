package br.edu.ifs.web1.todo.service;

import br.edu.ifs.web1.todo.dto.TarefaDTO;
import br.edu.ifs.web1.todo.form.TarefaForm;
import br.edu.ifs.web1.todo.model.Tarefa;
import br.edu.ifs.web1.todo.repository.TarefaRepository;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor // Gera construtor automático para o campo 'final'
public class TarefaService {

    private final TarefaRepository repo;

    public List<TarefaDTO> listar() {
        return repo.findAll()
                .stream()
                .map(TarefaDTO::fromEntity) // conversão simples e legível
                .toList();
    }

    @Transactional
    public TarefaDTO criar(TarefaForm form) {
        Tarefa tarefa = form.toEntity();
        repo.save(tarefa);
        return TarefaDTO.fromEntity(tarefa);
    }

    public Optional<TarefaDTO> atualizar(Long id, TarefaForm form) {
        return repo.findById(id)
                .map(t -> {
                    t.setTitulo(form.getTitulo());
                    t.setDescricao(form.getDescricao());
                    t.setConcluida(form.isConcluida());
                    repo.save(t);
                    return TarefaDTO.fromEntity(t);
                });
    }

    public boolean deletar(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
