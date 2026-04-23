package re.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Subject {
    @Id
    private String id;

    @ManyToMany(mappedBy = "subjects")
    private List<Student> students;
}
