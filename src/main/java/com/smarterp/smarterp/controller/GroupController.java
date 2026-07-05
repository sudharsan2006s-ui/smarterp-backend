package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.GroupMaster;
import com.smarterp.smarterp.repository.GroupRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin("*")
public class GroupController {

    private final GroupRepository repository;

    public GroupController(GroupRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<GroupMaster> getAllGroups() {
        return repository.findAll();
    }

    @PostMapping
    public GroupMaster saveGroup(@RequestBody GroupMaster group) {
        return repository.save(group);
    }

    @PutMapping("/{id}")
    public GroupMaster updateGroup(@PathVariable Long id, @RequestBody GroupMaster group) {
        group.setId(id);
        return repository.save(group);
    }

    @DeleteMapping("/{id}")
    public void deleteGroup(@PathVariable Long id) {
        repository.deleteById(id);
    }
}