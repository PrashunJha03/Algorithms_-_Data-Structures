package AuditRegistryADT;

public interface AuditRegistryADT<E> {
	void append(E element);
	void insertAt(int index, E element);
	E get(int index);
	E removeAt(int index);
	int indexOf(E element);
	int size();
	int capacity();
	boolean isEmpty();
	void trimTosize();
	void clear();
}
