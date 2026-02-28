
import java.util.Iterator; 
public class DoublyLinkedList<T> implements List<T>, Iterable<T> {
//public class DoublyLinkedList<T> implements List<T> {
	private Node head, tail;
	private int numberOfElements;

	public DoublyLinkedList() {
		head = null;
		tail = null;
		numberOfElements = 0;
	}
	
	@Override
	public void addLast(T item) {
		// TODO step 5
		Node newNode = new Node(item);

        if (tail == null) {      // list is empty 
            head = newNode;
            tail = newNode;
        } 
        
        else {                 // list is not empty
        tail.next = newNode;
        newNode.previous = tail;
        tail = newNode;
        }

    numberOfElements++;
}
			
	

	@Override
	public void addFirst(T item) {
		// step 4b , adds generic object to start of list
	  Node newNode = new Node(item);

       if (head == null) {        // if the list is empty
         head = newNode;
         tail = newNode;
        } 
        
        else {      // if not empty
        newNode.next = head;
        head.previous = newNode;
        head = newNode;
        }

    numberOfElements++;
			
	}

	@Override
	public T get(int position) {
		// step 3
		//starts from head and traverses by next references
	   if (position < 0 || position >= numberOfElements) {
        return null;
        }

        Node current = head;

        for (int i = 0; i < position; i++) {
            current = current.next;
        }

    return current.data;	
		//return null; 
	}

	@Override //Step 1
	public void print() {
	//starts from head and traverses by next references

    Node current = head;

    while (current != null) {
        System.out.print(current.data);
        if (current.next != null) {
            System.out.print(", ");
        }
        current = current.next;
    }
    System.out.println();

    }
				
	

	@Override
	public void printBackwards() {
		// step 2, sme thing as Print() but backwaards
		//starts from tail and traverses by next references

		Node current = tail;

        while (current != null) {
            System.out.print(current.data);
            if (current.previous != null) {
                System.out.print(", ");
            }
            current = current.previous;
        }
         System.out.println();
			
	}

	@Override
	/*
    if list is empty return false
    case 1 remove the head
   case remove tail
    case remove middle
    case if only one element
     case not found
    */
	public boolean remove(T item) {
		// step 7 
	        if (head == null) {
        return false;   // empty list
    }

    Node current = head;

    while (current != null) {

        if (current.data.equals(item)) {

            // case if only one element
            if (current == head && current == tail) {
                head = null;
                tail = null;
            }

             // case if removing head
            else if (current == head) {
                head = head.next;
                head.previous = null;
            }

            // case removing tail
            else if (current == tail) {
                tail = tail.previous;
                tail.next = null;
            }

            // case if removing middle
            else {
                current.previous.next = current.next;
                current.next.previous = current.previous;
            }

            numberOfElements--;
            return true;
        }//closes big if statement

        current = current.next;
    } //closes while
	return false;  //if not found
	}

	@Override
	public boolean isEmpty() {
		// step 6
	return numberOfElements == 0;
	
	    
	}

	@Override
	public int getLength() {
		// step 6 
	    return numberOfElements;

	}
	
	//iterator method
    @Override
    public Iterator<T> iterator() {
    return new DoublyLinkedListIterator();
    }	
	
	
	/** 
	 * Inner class representing a node in the linked list
	 */

	private class Node
	{
		private T data;
		private Node next, previous;

		private Node(T data) {
			this(data,null,null);
		}

		private Node (T data, Node next, Node prev) {
			this.data = data;
			this.next = next;
			this.previous = prev;
		}
	}

    
//class iterator?
private class DoublyLinkedListIterator implements Iterator<T> {
    private Node current = head;

    @Override
    public boolean hasNext() {
        return current != null;
    }

    @Override
    public T next() {
        T data = current.data;
        current = current.next;
        return data;
    }
}



}

