package com.example.demo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class JdbcTemplateTodoRepository implements TodoRepository {

	private final JdbcTemplate jdbcTemplate;

	public JdbcTemplateTodoRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@PostConstruct
	public void init() {
		createTodoTableIfNotExists();
	}

	@Override
	public List<Todo> findAll() {
		String sql = "SELECT * FROM todos";
		return jdbcTemplate.query(sql, new TodoRowMapper());
	}

	@Override
	public Todo findById(Long id) {
		String sql = "SELECT * FROM todos WHERE id = ?";
		return jdbcTemplate.queryForObject(sql, new TodoRowMapper(), id);
	}

	@Override
	public void save(Todo todo) {
		String sql = "INSERT INTO todos (title, completed) VALUES (?, ?)";
		jdbcTemplate.update(sql, todo.getTitle(), todo.isCompleted());
	}

	@Override
	public void update(Todo todo) {
		String sql = "UPDATE todos SET title = ?, completed = ? WHERE id = ?";
		jdbcTemplate.update(sql, todo.getTitle(), todo.isCompleted(), todo.getId());
	}

	@Override
	public void delete(Long id) {
		String sql = "DELETE FROM todos WHERE id = ?";
		jdbcTemplate.update(sql, id);
	}

	private Todo mapResultSetToTodo(ResultSet resultSet) throws SQLException {
		Todo todo = new Todo();
		todo.setId(resultSet.getLong("id"));
		todo.setTitle(resultSet.getString("title"));
		todo.setCompleted(resultSet.getBoolean("completed"));
		return todo;
	}

	private void createTodoTableIfNotExists() {
		String sql = "CREATE TABLE IF NOT EXISTS todos ( id SERIAL PRIMARY KEY,"
				+ "title VARCHAR(255) NOT NULL, completed BOOLEAN NOT NULL)";
		jdbcTemplate.execute(sql);
	}

	private class TodoRowMapper implements RowMapper<Todo> {
		@Override
		public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
			return mapResultSetToTodo(rs);
		}
	}

}