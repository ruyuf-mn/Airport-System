package Airport_System;

public class LLQueue<E> implements Queue<E> {

    static class Node<E> {

        private E element; // reference to the element stored at this node
        private Node<E> next; // reference to the subsequent node in the list

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }

        public void setelement(E element) {
            this.element = element;
        }
    }

    protected Node<E> front;
    protected Node<E> rear;
    protected long size;

    public LLQueue() { // constructor
        front = null;
        rear = null;
        size = 0;
    }

    public long getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() { // returns (but does not remove) the first element
        if (isEmpty()) {
            return null;
        }
        return front.getElement();
    }

    public E last() { // returns (but does not remove) the last element
        if (isEmpty()) {
            return null;
        }
        return rear.getElement();
    }

    public void Enqueue(E elem) {
        Node<E> newest = new Node<E>(elem, null);
        if (isEmpty()) {
            front = newest; // special case of a previously empty queue 
        } else {
            rear.setNext(newest); // add node at the tail of the list 
        }
        rear = newest; // update the reference to the tail node 
        size++;
    }

    public E Dequeue() {
        if (isEmpty()) {
            return null;
        }
        E answer = front.getElement();
        front = front.getNext();
        size--;
        if (size == 0) {
            rear = null; // the queue is now empty
        }
        return answer;
    }

    //project methods
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty");

        } else {
            long s = getSize();
            for (int i = 0; i < s; i++) {
                E ele = Dequeue();
                System.out.println(ele);
                Enqueue(ele);
            }
        }
    }

    public Flight searchFlight(String flightNumber) {
        long s = getSize();
        Flight flight = null;
        for (int i = 0; i < s; i++) {
            E ele = Dequeue();
            if (((Flight) ele).getFlight_number().equals(flightNumber)) {
                flight = (Flight) ele;
            }
            Enqueue(ele);
        }
        return flight;
    }

    public LLQueue<Flight> pilotFlights(String pilotName) {

        LLQueue<Flight> flights = new LLQueue<>();
        long s = getSize();
        for (int i = 0; i < s; i++) {
            E ele = Dequeue();
            if (((Flight) ele).getPilot().getName().equals(pilotName)) {
                flights.Enqueue((Flight) ele);
            }
            Enqueue(ele);
        }
        return flights;
    }

    public LLQueue<Flight> destinationFlights(String destination) {
        LLQueue<Flight> flights = new LLQueue<>();
        long s = getSize();
        for (int i = 0; i < s; i++) {
            E ele = Dequeue();
            if (((Flight) ele).getDestination().equals(destination)) {
                flights.Enqueue((Flight) ele);
            }
            Enqueue(ele);
        }
        return flights;
    }

   
    public Flight longestFlight() {
        if (isEmpty()) {
            return null;
        }
        long s = getSize();
        Flight longestFlight = (Flight) first();
        for (int i = 0; i < s; i++) {
            E ele = Dequeue();
            if (((Flight) ele).getFlight_duration() > longestFlight.getFlight_duration()) {
                longestFlight = (Flight) ele;
            }
            Enqueue(ele);
        }
        return longestFlight;
    }

}
