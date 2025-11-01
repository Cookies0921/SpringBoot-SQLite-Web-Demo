package org.example.SpringBootSQLiteWebDemo.Demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/API/Demo")
public class DemoController {
    private final DemoRepository demoRepository;

    public DemoController(DemoRepository demoRepository){
        this.demoRepository = demoRepository;
    }

    @GetMapping
    public List<Demo> list() {
        return demoRepository.FindAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        String Name = (String) body.get("Name");
        if (Name == null || Name.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "名称不能为空"));
        }
        int newID = demoRepository.Insert(Name.trim());
        if (newID == -1) {
            return ResponseEntity.ok(Map.of("error", "名称已存在"));
        }
        return ResponseEntity.created(URI.create("/API/Demo/" + newID))
                .body(Map.of("ID", newID, "Name", Name.trim()));
    }

    @PutMapping("/{ID}")
    public ResponseEntity<?> update(@PathVariable int ID, @RequestBody Map<String, Object> body) {
        String Name = (String) body.get("Name");
        if (Name == null || Name.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "名称不能为空"));
        }
        int rows = demoRepository.Update(ID, Name.trim());
        if (rows == -1) {
            return ResponseEntity.ok(Map.of("error", "名称已存在"));
        }
        return ResponseEntity.ok(Map.of("updated", rows));
    }

    @DeleteMapping("/{ID}")
    public ResponseEntity<?> delete(@PathVariable int ID) {
        int rows = demoRepository.Delete(ID);
        return ResponseEntity.ok(Map.of("deleted", rows));
    }
}
