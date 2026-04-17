package com.mini_ss10.controller;

import com.mini_ss10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/task")
public class TaskController {
    private List<TaskItem> taskItems;

    public TaskController() {
        taskItems = new ArrayList<>();
        taskItems.add(new TaskItem("1", "Lập trình Java Căn bản", LocalDate.parse("2026-18-2"), "high"));
        taskItems.add(new TaskItem("2", "Spring MVC Chuyên sâu", LocalDate.parse("2026-18-2"), "high"));
        taskItems.add(new TaskItem("3", "Làm chủ Thymeleaf", LocalDate.parse("2026-18-2"), "high"));
        taskItems.add(new TaskItem("4", "Jakarta EE Thực chiến", LocalDate.parse("2026-18-2"), "high"));
    }

    @GetMapping
    public String listtaskItems(Model model) {
        model.addAttribute("task-list", taskItems);
        return "task-list   ";
    }
}
