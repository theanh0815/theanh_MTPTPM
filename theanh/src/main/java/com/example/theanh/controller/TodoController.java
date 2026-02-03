package com.example.theanh.controller;

import com.example.theanh.model.TodoItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Controller
@RequestMapping("/todos")
public class TodoController {
    
    private final List<TodoItem> todoList = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public TodoController() {
        // Add some sample data
        todoList.add(new TodoItem(idCounter.getAndIncrement(), "Học Java Spring Boot", "Hoàn thành bài tập cá nhân"));
        todoList.add(new TodoItem(idCounter.getAndIncrement(), "Đi chợ", "Mua rau củ quả"));
    }

    @GetMapping
    public String listTodos(Model model) {
        model.addAttribute("todos", todoList);
        model.addAttribute("newTodo", new TodoItem());
        return "todo-list";
    }

    @PostMapping("/add")
    public String addTodo(@ModelAttribute TodoItem todoItem) {
        todoItem.setId(idCounter.getAndIncrement());
        todoList.add(todoItem);
        return "redirect:/todos";
    }

    @PostMapping("/update/{id}")
    public String updateTodo(@PathVariable Long id, 
                            @RequestParam String title,
                            @RequestParam String description,
                            @RequestParam String status) {
        todoList.stream()
                .filter(todo -> todo.getId().equals(id))
                .findFirst()
                .ifPresent(todo -> {
                    todo.setTitle(title);
                    todo.setDescription(description);
                    todo.setStatus(status);
                });
        return "redirect:/todos";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoList.removeIf(todo -> todo.getId().equals(id));
        return "redirect:/todos";
    }

    @GetMapping("/edit/{id}")
    @ResponseBody
    public TodoItem getTodoById(@PathVariable Long id) {
        return todoList.stream()
                .filter(todo -> todo.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
