package com.re.session10.controller;

import com.re.session10.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static List<TaskItem> taskList = new ArrayList<>();

    static {
        taskList.add(new TaskItem("T1", "Học lập trình Java", LocalDate.now().plusDays(5), "HIGH"));
        taskList.add(new TaskItem("T2", "Làm bài tập Spring", LocalDate.now().plusDays(10), "MEDIUM"));
        taskList.add(new TaskItem("T3", "Đi chạy bộ", LocalDate.now().plusDays(2), "LOW"));
    }

    @GetMapping
    public String getTaskList(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("taskItem", new TaskItem(null, "", null, "LOW"));
        return "task-form";
    }

    @PostMapping("/save")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem task,
                           BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "task-form";
        }


        task.setId(UUID.randomUUID().toString().substring(0, 5));
        taskList.add(task);
        return "redirect:/tasks";
    }
}