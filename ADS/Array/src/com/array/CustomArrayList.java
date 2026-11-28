package com.array;

public class CustomArrayList<T> implements ListADT<T> {
	
	private Object[] elements;
	private static final int INITIAL_CAPACITY = 5;
	private int size = 0;

	public CustomArrayList() {
		elements = new Object[INITIAL_CAPACITY];
	}

	@Override
	public void add(T data) {
		ensureCapacity();
		elements[size] = data;
		size++;
	}

	private void ensureCapacity() {
		if(size>=elements.length)
		{
			var newElements = new Object[elements.length * 2];
			System.arraycopy(elements, 0, newElements, 0, elements.length);
			elements = newElements;
		}
		
	}

	@Override
	public void add(int index, T data) throws ListIndexException {
		if(index < 0)
		{
			throw new ListIndexException("Invalid Index - Negative Indexing Not Allowed");
			
		}
		if (index > size)
		{
			throw new ListIndexException("Invalid Index For Insertion. Possible Range is 0 -" + size);
		}
		
		ensureCapacity();
		if(index == size)
		{
			elements[size] = data;
			size++;
			return;
		}
		for (int i = size; i > index; i--)
		{
			elements[i] = elements[i - 1];
		}
		elements[index] = data;
		size++;
	}

	
	@SuppressWarnings("unchecked")
	@Override
	public T get(int index) throws ListIndexException {
		
		if(index >= size)
		{
			throw new ListIndexException("Invalid Index - "+ index + " for a list of size "+size);
		}
		
		if(index < 0)
		{
			throw new ListIndexException("Invalid Index - negative indexing now allowed");
		}
		return null;
	}

	@Override
	public T remove(T data) {
		return null;
	}

	@Override
	public T delete(int index) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int capacity() {
		// TODO Auto-generated method stub
		return 0;
	}

	

}
