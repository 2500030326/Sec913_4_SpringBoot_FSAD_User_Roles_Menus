package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Tasks;
import mth.repository.TasksRepository;

@Service
public class TasksService {

    @Autowired
    TasksRepository TR;

    // ADD TASK
    public Object addTask(Tasks T)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            TR.save(T);

            response.put("code", 200);
            response.put("message", "Task Added Successfully");
        }
        catch(Exception e)
        {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // LIST TASKS
    public List<Tasks> listTasks()
    {
        return TR.findAll();
    }

    // DELETE TASK
    public Object deleteTask(Long id)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            TR.deleteById(id);

            response.put("code", 200);
            response.put("message", "Task Deleted Successfully");
        }
        catch(Exception e)
        {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }
}