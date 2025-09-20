package Airport_System;

public interface Queue<E> {

    public long getSize();
    
    public boolean isEmpty();
    
    public E first();
    
    public void Enqueue(E e);
    
    public E Dequeue();
   
}