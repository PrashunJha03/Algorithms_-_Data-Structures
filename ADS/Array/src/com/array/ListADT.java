package com.array;

public interface ListADT<E> {
	void add(E data);
	void add(int index, E data) throws ListIndexException;
	E get(int index) throws ListIndexException;
	E remove(E data);
	E delete(int index);
	int size();
	boolean isEmpty();
	void clear();
	int capacity();
	
}
