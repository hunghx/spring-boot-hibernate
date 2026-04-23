package re.hibernate.repository;

import re.hibernate.entity.Student;

import java.util.List;
import java.util.Optional;

public interface IStudentRepository {
    //    DAO Pattern :
    List<Student> findAll();
    Optional<Student> findById(String id);
    void save(Student student);
    void update(Student student);
    void deleteById(String id);
    // tìm kiếm và săp xếp
    // Chuẩn hóa bộ Dao Pattern cho 1 thực thể
}
