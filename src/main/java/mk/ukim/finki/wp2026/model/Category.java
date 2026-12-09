package mk.ukim.finki.wp2026.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {
    private Long id;
    private String name;
    private String description;

    private static Long nextId = 1L;

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
        this.id = nextId++;
    }
}
