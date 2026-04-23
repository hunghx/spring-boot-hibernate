package re.hibernate.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity(name = "Student") //Hibernate sử dụng tên thực thể để truy vấn
@Table(name = "students") // tên bảng, ràng buộc
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "student_name", length = 50, nullable = false, unique = false)
    private String name;
    private String email;
    private LocalDate birthDate;
    @Column(columnDefinition = "CHAR(10)")  // char(10)
    private String phone;
    @Column(precision = 3, scale = 2)
    private BigDecimal gpa; // >=0.00 và  <=4.00
    // Mỗi quan hệ 1 chiều : chỉ cần định nghĩa bên phía chứa khóa ngoại

    @ManyToOne
    @JoinColumn(name = "class_id")
    private Classes classes;

    // Khác biệt 1-1 và n-n
    @OneToOne
    @JoinColumn(name = "cccd_id") // unique
    private CCCD cccd;

    @ManyToMany
    @JoinTable(name = "student_subject",
        joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects;
}
