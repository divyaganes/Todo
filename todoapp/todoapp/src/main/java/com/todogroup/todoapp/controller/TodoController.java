package com.todogroup.todoapp.controller;

import com.todogroup.todoapp.entity.TodoEntity;
import com.todogroup.todoapp.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TodoController {

    private final TodoRepository todoRepository;

    @Autowired
    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping({"/", "/home"})
    public String showHomePage(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        return "index";  // loads src/main/resources/templates/index.html
    }
    @PostMapping("/add")
    public String add(@RequestParam String title){
        TodoEntity newTodo = TodoEntity.builder()
                .title(title)
                .completed(false)
                .build();
        todoRepository.save(newTodo);
        return "redirect:/";


        }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id){
        TodoEntity existingTodo= todoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("toDo not found:"+id));
        existingTodo.setCompleted(true);
        todoRepository.save(existingTodo);
        return "redirect:/";

    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        TodoEntity existingTodo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found: " + id));
        todoRepository.delete(existingTodo);
        return "redirect:/";
    }

}

