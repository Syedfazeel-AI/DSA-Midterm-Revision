package HashTables;
public interface IHashTables {
    int size();
    int hash(Object key);
    Object get(Object key);
    Object put(Object key, Object value);
    Object remove(Object key);
}
