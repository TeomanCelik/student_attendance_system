package ybs316.project;

import java.util.List;

public interface Repository<T extends Identifiable> {

    boolean add(T entity);

    boolean delete(long id);

    T getById(long id);

    // EKLENDİ → generic collection şartı + service kullanımı için
    List<T> getAll();
}
