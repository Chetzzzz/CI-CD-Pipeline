package com.example.Demo_Manual_CICD;



import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
public class DemoController {

    private final Map<Integer, String> items = new HashMap<>();
    private int nextId = 1;

    // GET all items
    @GetMapping
    public Map<Integer, String> getAll() {
        return items;
    }

    // GET one item by id
    @GetMapping("/{id}")
    public String getById(@PathVariable int id) {
        if (!items.containsKey(id)) {
            return "Item not found";
        }
        return items.get(id);
    }

    // POST (create) - send raw text in body
    @PostMapping
    public String create(@RequestBody String value) {
        int id = nextId;
        nextId = nextId + 1;
        items.put(id, value);
        return "Created item " + id + ": " + value;
    }

    // PUT (update) - send raw text in body
    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody String value) {
        if (!items.containsKey(id)) {
            return "Item not found";
        }
        items.put(id, value);
        return "Updated item " + id + ": " + value;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        if (!items.containsKey(id)) {
            return "Item not found";
        }
        items.remove(id);
        return "Deleted item " + id;
    }
}
