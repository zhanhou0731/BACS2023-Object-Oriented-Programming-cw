package ADT;
import java.util.Iterator;

public class SortedLinkedList<T extends Comparable<T>> implements ListInterface<T>{
    private Node firstNode;
  private int numberOfEntries;

  public SortedLinkedList() {
    firstNode = null;
    numberOfEntries = 0;
  }

    @Override
  public boolean add(T newEntry) {
    Node newNode = new Node(newEntry);

    Node nodeBefore = null;
    Node currentNode = firstNode;
    while (currentNode != null && newEntry.compareTo(currentNode.data) > 0) {
      nodeBefore = currentNode;
      currentNode = currentNode.next;
    }

    if (isEmpty() || (nodeBefore == null)) { // CASE 1: add at beginning
      newNode.next = firstNode;
      firstNode = newNode;
    } else {	// CASE 2: add in the middle or at the end, i.e. after nodeBefore
      newNode.next = currentNode;
      nodeBefore.next = newNode;
    }
    numberOfEntries++;
    return true;
  }
  
  @Override
public boolean add(int newPosition, T newEntry) {
    // ignore the newPosition or re-sort after insertion
    return add(newEntry);  // Calls existing add(T newEntry) method that keeps the list sorted
}

  public boolean remove(T anEntry) {
    if(isEmpty()){
        return false;
    }else{
        
        Node currentNode = firstNode;
        Node beforeNode = null;
        while(currentNode !=null && currentNode.data.compareTo(anEntry)<0){
            beforeNode = currentNode;
            currentNode = currentNode.next;
        }
        if(currentNode != null && currentNode.data.equals(anEntry)){
            if (currentNode == firstNode) {
                firstNode = firstNode.next;
                numberOfEntries--; // <- ADD THIS
                return true;
            }
            else{
                beforeNode.next = currentNode.next;
                numberOfEntries--;
                return true;
            }
        }
    }
    return false;
  }
  
    @Override
  public T remove(int givenPosition) {
    if (givenPosition < 1 || givenPosition > numberOfEntries) {
        throw new IndexOutOfBoundsException("Invalid position: " + givenPosition);
    }

    T result;
    if (givenPosition == 1) { // Remove first node
        result = firstNode.data;
        firstNode = firstNode.next;
    } else {
        Node nodeBefore = firstNode;
        for (int i = 1; i < givenPosition - 1; i++) {
            nodeBefore = nodeBefore.next;
        }

        Node nodeToRemove = nodeBefore.next;
        result = nodeToRemove.data;
        nodeBefore.next = nodeToRemove.next;
    }

    numberOfEntries--;
    return result;
}

  public boolean contains(T anEntry) {
    boolean found = false;
    Node tempNode = firstNode;

    while (!found && (tempNode != null)) {
      if (anEntry.compareTo(tempNode.data) <= 0) {
        found = true;
      } else {
        tempNode = tempNode.next;
      }
    }
    if (tempNode != null && tempNode.data.equals(anEntry)) {
      return true;
    } else {
      return false;
    }
  }

    @Override
  public final void clear() {
    firstNode = null;
    numberOfEntries = 0;
  }

    @Override
  public int getNumberOfEntries() {
    return numberOfEntries;
  }

    @Override
  public boolean isEmpty() {
    return (numberOfEntries == 0);
  }

    @Override
  public String toString() {
    String outputStr = "";
    Node currentNode = firstNode;
    while (currentNode != null) {
      outputStr += currentNode.data + "\n";
      currentNode = currentNode.next;
    }
    return outputStr;
  }

  private class Node {

    private T data;
    private Node next;

    private Node(T data) {
      this.data = data;
      next = null;
    }

    private Node(T data, Node next) {
      this.data = data;
      this.next = next;
    }
  }
  
  public Iterator<T> getIterator(){
      return new SortedLinkedIterator();
  }
  
  private class SortedLinkedIterator implements Iterator<T>{
      private Node currentNode = firstNode;
      
      @Override
      public boolean hasNext(){
          return currentNode != null;
      }
      
      @Override
      public T next(){
          T currentData = null;
          if(hasNext()){
              currentData = currentNode.data;
              currentNode = currentNode.next;
          }
          return currentData;
      }
  }
  
    @Override
  public T getEntry(int givenPosition) {
    if (givenPosition >= 1 && givenPosition <= numberOfEntries) {
        Node currentNode = firstNode;
        for (int i = 1; i < givenPosition; i++) {
            currentNode = currentNode.next;
        }
        return currentNode.data;
    } else {
        throw new IndexOutOfBoundsException("Invalid position: " + givenPosition);
    }
}
  
    @Override
  public boolean replace(int givenPosition, T newEntry) {
    throw new UnsupportedOperationException("Cannot replace element in a sorted list.");
}
  
    @Override
  public boolean isFull(){
      return false;
  }
}
