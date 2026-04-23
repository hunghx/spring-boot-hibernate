package re.hibernate.repository;

import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;
import re.hibernate.entity.Classes;

import java.util.List;
import java.util.Optional;
@Repository
@RequiredArgsConstructor
public class ClassesRepositoryImpl implements IClassesRepository{
    private final SessionFactory sessionFactory;
    @Override
    public boolean existByClassName(String className) {
        return false;
    }

    @Override
    public List<Classes> findAllByClassName(String className) {
        return List.of();
    }

    @Override
    public Optional<Classes> findById(String s) {
        try(Session session = sessionFactory.openSession()){
            return Optional.ofNullable(session.get(Classes.class, s));
        }catch (Exception ex){
            ex.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<Classes> findAll() {
        try(Session session = sessionFactory.openSession()){
            return session.createQuery("FROM Classes ", Classes.class).list();
        }catch (Exception ex){
            ex.printStackTrace();
            return List.of();
        }
    }

    @Override
    public void save(Classes entity) {
        try(Session session = sessionFactory.getCurrentSession()){
            // mở 1 transaction

            // Lưu đối tượng
            session.persist(entity);
        }catch (Exception ex){
            ex.printStackTrace();

        }
    }

    @Override
    public void update(Classes entity) {
        try(Session session = sessionFactory.getCurrentSession()){
            // Lưu đối tượng
            session.merge(entity);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void delete(Classes entity) {
        try(Session session = sessionFactory.getCurrentSession()){
            // mở 1 transaction
            // Lưu đối tượng
            session.remove(entity);
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
