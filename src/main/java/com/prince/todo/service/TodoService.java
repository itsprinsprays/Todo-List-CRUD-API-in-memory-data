package com.prince.todo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.prince.todo.entity.Todo;
import com.prince.todo.exception.ResourceNotFoundException;

@Service
public class TodoService {
	
	private final List<Todo> todos = new ArrayList<>();
	private long id = 1;
	
	public List<Todo> getAll() {
		return todos;
	}
	
	public Todo getById(Long id) {
		return todos.stream()
				.filter(todo -> todo.getID().equals(id))
				.findFirst()
				.orElseThrow(() -> new ResourceNotFoundException("Todo with id " + id + " not existing"));
	}
	
	public Todo createTodo(Todo todo) {
		todo.setID(id++);
		todos.add(todo);
		return todo;
	} 
	
	public Todo updateTodo(Long id, Todo updatedTodo) {
		for (Todo todo : todos) {
		    if (todo.getID().equals(id)) {
		        todo.setTitle(updatedTodo.getTitle());
		        todo.setCompleted(updatedTodo.isCompleted());
		        todo.setCreatedAt(updatedTodo.getCreatedAt());
		        return todo;
		    }
		}
		throw new ResourceNotFoundException("Todo with id " + id + " not existing");
	}
	
	public void deleteTodo(Long id) {
		
		 boolean remove = todos.removeIf(todo -> todo.getID().equals(id));
		 if(!remove) {
			 throw new ResourceNotFoundException("Todo with id " + id + " not existing");
		 }
	}
	

}
