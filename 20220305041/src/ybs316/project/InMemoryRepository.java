package ybs316.project;

import java.util.*;
import java.util.function.Function;

public class InMemoryRepository<T extends Identifiable> implements Repository<T> {

    private final Map<Long, T> storage = new HashMap<>();

    @Override
    public boolean add(T entity) {
        if (storage.containsKey(entity.getId())) {
            return false;
        }
        storage.put(entity.getId(), entity);
        return true;
    }

    @Override
    public boolean delete(long id) {
        return storage.remove(id) != null;
    }

    @Override
    public T getById(long id) {
        return storage.get(id);
    }

    // EKLENDİ → Generic Collection zorunluluğu
    @Override
    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    // EKLENDİ → Generic Method zorunluluğu + Lambda/Stream kullanımı
    public <R> List<R> map(Function<T, R> mapper) {
        return storage.values()
                .stream()
                .map(mapper)
                .toList();
    }
}
