package org.management.hcmk24cntt1_caotatthanh.controller;

import jakarta.validation.Valid;
import org.management.hcmk24cntt1_caotatthanh.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final List<TaskItem> taskList = new ArrayList<>();

    public TaskController() {

        taskList.add(
                new TaskItem(
                        "T01",
                        "Làm bài tập Java",
                        LocalDate.now().plusDays(2),
                        "HIGH"
                )
        );

        taskList.add(
                new TaskItem(
                        "T02",
                        "Đọc tài liệu Spring MVC",
                        LocalDate.now().plusDays(5),
                        "MEDIUM"
                )
        );

        taskList.add(
                new TaskItem(
                        "T03",
                        "Thiết kế giao diện",
                        LocalDate.now().plusDays(7),
                        "LOW"
                )
        );
    }

    // Hiển thị danh sách
    @GetMapping
    public String showList(Model model) {

        model.addAttribute("tasks", taskList);

        return "task-list";
    }

    // Hiển thị form
    @GetMapping("/add")
    public String showForm(Model model) {

        model.addAttribute("taskItem", new TaskItem());

        return "task-form";
    }

    // Xử lý submit form
    @PostMapping("/save")
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        // Nếu validate lỗi
        if (result.hasErrors()) {
            return "task-form";
        }

        // Thêm vào list
        taskList.add(taskItem);

        // Redirect tránh duplicate khi F5
        return "redirect:/tasks";
    }
}