package com.taize.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taize.todolist.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
