package com.codeittoday.todo.todo_app_first.todoapp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TodoService {
	private static List<Todo> todos = new ArrayList<Todo>();
	private static int todosCount=0;
	static {
		todos.add(new Todo(++todosCount,"Aditya","Learn Java",LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todosCount,"Aditya","Learn DSA",LocalDate.now().plusYears(2),false));
		todos.add(new Todo(++todosCount,"Aditya","Learn DSA",LocalDate.now().plusYears(3),false));
	}
	
	public List<Todo> findByUsername(String username){
		return todos;
	}
	
	public void addTodo( String username,String description, LocalDate target, boolean done ){
		todos.add(new Todo(++todosCount,username,description,LocalDate.now().plusYears(1),done));
	}
	
}
