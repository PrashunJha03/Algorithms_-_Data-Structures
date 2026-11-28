
package AuditRegistryADT;

public class AuditLogBuffer<E> implements AuditRegistryADT<E> {

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public AuditLogBuffer(int DEFAULT_CAPACITY) {
    	   if (DEFAULT_CAPACITY < 0) {
    	        throw new IllegalArgumentException("Invalid capacity");
    	    }
        elements = (E[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    // Helper Method 1: Ensure sufficient capacity
    @SuppressWarnings("unchecked")
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            int newCapacity = Math.max(elements.length * 2, minCapacity);

            E[] newElements = (E[]) new Object[newCapacity];

            System.arraycopy(elements, 0, newElements, 0, size);

            elements = newElements;
        }
    }

    // Helper Method 2: Validate access index
    private void checkAccessIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                "Index: " + index + ", Size: " + size
            );
        }
    }

    // Helper Method 3: Validate insertion index
    private void checkInsertIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                "Index: " + index + ", Size: " + size
            );
        }
    }

    // 1. Append
    @Override
    public void append(E element) {
        ensureCapacity(size + 1);
        elements[size] = element;
        size++;
    }

    // 2. Insert at index
    @Override
    public void insertAt(int index, E element) {
        checkInsertIndex(index);
        ensureCapacity(size + 1);

        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
    }

    // 3. Get element
    @Override
    public E get(int index) {
        checkAccessIndex(index);
        return elements[index];
    }

    // 4. Remove at index
    @Override
    public E removeAt(int index) {
        checkAccessIndex(index);

        E removedElement = elements[index];

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        size--;
        elements[size] = null;

        return removedElement;
    }

    // 5. Find element index
    @Override
    public int indexOf(E element) {
        for (int i = 0; i < size; i++) {
            if (element == null) {
                if (elements[i] == null) {
                    return i;
                }
            } else if (element.equals(elements[i])) {
                return i;
            }
        }

        return -1;
    }

    // 6. Return current size
    @Override
    public int size() {
        return size;
    }

    // 7. Return capacity
    @Override
    public int capacity() {
        return elements.length;
    }

    // 8. Check whether empty
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

  
    // 10. Clear all elements
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

	@Override
	public void trimTosize() {
	  if (size < elements.length) {
	            @SuppressWarnings("unchecked")
	            E[] newElements = (E[]) new Object[size];

	            System.arraycopy(elements, 0, newElements, 0, size);

	            elements = newElements;
	        }
			
		}
		
    

}
