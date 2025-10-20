package br.edu.ifs.web1.todo.controller;

import br.edu.ifs.web1.todo.model.Tarefa;
import br.edu.ifs.web1.todo.repository.TarefaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    private final TarefaRepository repo;

    public TarefaController(TarefaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Tarefa> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Tarefa adicionar(@RequestBody Tarefa tarefa) {
        return repo.save(tarefa);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        tarefa.setId(id);
        return repo.save(tarefa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
