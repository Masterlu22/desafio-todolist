package com.desafio_to_do_list.desafio_to_do_list.repository;

import com.desafio_to_do_list.desafio_to_do_list.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
