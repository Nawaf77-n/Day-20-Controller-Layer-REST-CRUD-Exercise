package com.example.day20contollerlayerrestcrudexercise.Controller;

import com.example.day20contollerlayerrestcrudexercise.API.ApiResponse;
import com.example.day20contollerlayerrestcrudexercise.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added Successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask (@PathVariable int index, @RequestBody Task task) {
        tasks.set(index, task);

        return new ApiResponse("Task updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask (@PathVariable int index) {
        tasks.remove(index);

        return new ApiResponse("Task removed successfully");
    }

    @PutMapping("/update/status/{index}")                                       //@RequestBody Task task maybe i might have to add it here
    public ApiResponse changeStatus (@PathVariable int index) {

        for (Task task : tasks) {

            if (task.getId() == index) {

                task.setStatus(!task.isStatus());

                return new ApiResponse("Status updated");
            }
        }
        return null;
    }


    @GetMapping("/get/{title}")
    public Task getTaskByTitle (@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;

    }





}
