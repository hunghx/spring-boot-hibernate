package re.hibernate.repository;

import re.hibernate.entity.Classes;

import java.util.List;

public interface IClassesRepository extends IGenericDao<Classes, String> {
    boolean existByClassName(String className);
    List<Classes> findAllByClassName(String className);
}
