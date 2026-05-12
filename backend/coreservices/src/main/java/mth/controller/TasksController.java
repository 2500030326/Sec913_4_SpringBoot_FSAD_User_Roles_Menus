package mth.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.models.Tasks;
import mth.services.TasksService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/taskservice")
public class TasksController {

    @Autowired
    TasksService TS;

    // ADD TASK
    @PostMapping("/add")
    public Object addTask(@RequestBody Tasks T)
    {
        return TS.addTask(T);
    }

    // LIST TASKS
    @GetMapping("/list")
    public List<Tasks> listTasks()
    {
        return TS.listTasks();
    }

    // DELETE TASK
    @DeleteMapping("/delete/{id}")
    public Object deleteTask(@PathVariable Long id)
    {
        return TS.deleteTask(id);
    }
}