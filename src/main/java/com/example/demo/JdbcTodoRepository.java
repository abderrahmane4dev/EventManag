package com.example.demo;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
//@Repository
public class JdbcTodoRepository implements TodoRepository {

	private final DataSource dataSource;

	@Override
	public List<Todo> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Todo findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(Todo todo) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}
}