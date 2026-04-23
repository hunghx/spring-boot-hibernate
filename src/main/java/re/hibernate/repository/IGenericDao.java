package re.hibernate.repository;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

public interface IGenericDao <T, ID extends Serializable>{
    Optional<T> findById(ID id);
    List<T> findAll();
    void save(T entity);
    void update(T entity);
    void delete(T entity);
//    void deleteById(ID id);
}
