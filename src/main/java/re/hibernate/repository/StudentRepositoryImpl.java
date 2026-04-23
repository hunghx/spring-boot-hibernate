package re.hibernate.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import re.hibernate.entity.Student;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryImpl implements IStudentRepository {
    private final SessionFactory sessionFactory;

    // Tạo truy vấn với Hibernate
    // lấy danh sách student

    @Override
    public List<Student> findAll() {
        Session session = sessionFactory.openSession();
        String hql = "FROM Student"; // SELECT , UPDATE, DELETE và INSERT
        Query<Student> query = session.createQuery(hql, Student.class);
        List<Student> list = query.setMaxResults(10).setFirstResult(10).getResultList();
        session.close();
        return list;
    }

    // Lấy theo id

    @Override
    public Optional<Student> findById(String id) {
//        Session session = sessionFactory.openSession();
//        String hql = "FROM Student WHERE id = :id"; // SELECT , UPDATE, DELETE và INSERT
//        Query<Student> query = session.createQuery(hql, Student.class);
//        query.setParameter("id", id);
//        Student student = query.getSingleResult();
//        session.close();
//        return Optional.ofNullable(student);
        Session session = sessionFactory.openSession();
        Student s = session.get(Student.class, id);
        session.close();
        return Optional.ofNullable(s);
    }

    // Thêm

    @Override
    public void save(Student student) {
        Session session = sessionFactory.openSession();
        session.persist(student);
        session.close();
    }

    @Override
    public void update(Student student) {
        Session session = sessionFactory.openSession();
        session.merge(student);
        session.close();
    }

    @Override
    public void deleteById(String id) {
        Session session = sessionFactory.openSession();
        session.remove(session.get(Student.class, id));
        session.close();
    }
}
