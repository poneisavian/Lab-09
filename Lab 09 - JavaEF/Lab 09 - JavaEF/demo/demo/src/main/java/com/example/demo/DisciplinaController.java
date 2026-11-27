package com.example.demo;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    @Autowired
    private DisciplinaRepo disciplinaRepo;

    // Rota para listar todas as disciplinas
    @GetMapping
    public Iterable<Disciplina> getDisciplinas() {
        return disciplinaRepo.findAll();
    }

    // Rota para buscar uma disciplina pelo ID
    @GetMapping("/{id}")
    public Optional<Disciplina> getDisciplina(@PathVariable long id) {
        return disciplinaRepo.findById(id);
    }

    // Rota para criar uma nova disciplina
    @PostMapping
    public Disciplina createDisciplina(@RequestBody Disciplina d) {
        return disciplinaRepo.save(d);
    }

    // Rota para atualizar uma disciplina existente
    @PutMapping("/{id}")
    public Optional<Disciplina> updateDisciplina(@RequestBody Disciplina novaDisciplina, @PathVariable long id) {
        Optional<Disciplina> opt = disciplinaRepo.findById(id);
        
        if (opt.isPresent()) {
            Disciplina d = opt.get();
            d.setNome(novaDisciplina.getNome());
            d.setSigla(novaDisciplina.getSigla());
            d.setCurso(novaDisciplina.getCurso());
            d.setSemestre(novaDisciplina.getSemestre());
            
            disciplinaRepo.save(d);
            return opt;
        }
        
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada.");
    }

    // Rota para deletar uma disciplina
    @DeleteMapping("/{id}")
    public void deleteDisciplina(@PathVariable long id) {
        disciplinaRepo.deleteById(id);
    }
}
