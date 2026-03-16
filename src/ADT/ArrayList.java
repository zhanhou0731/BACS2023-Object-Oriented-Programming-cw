package ADT;

import java.io.Serializable;

public class ArrayList<T> implements ListInterface<T>, Serializable {

    private T[] array;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 5;

    public ArrayList() {
      this(DEFAULT_CAPACITY);
    }

    public ArrayList(int initialCapacity) {
      numberOfEntries = 0;
      array = (T[]) new Object[initialCapacity];
    }

    @Override
    public boolean add(T newEntry) {
      if(isArrayFull())
          doubleUp();

      array[numberOfEntries] = newEntry;
      numberOfEntries++;
      return true;
    }

    @Override
    public boolean add(int newPosition, T newEntry) {
        if(isArrayFull())
          doubleUp();
      boolean isSuccessful = true;

      if ((newPosition >= 1) && (newPosition <= numberOfEntries + 1)) {
          makeRoom(newPosition);
          array[newPosition - 1] = newEntry;
          numberOfEntries++;
      } else {
        isSuccessful = false;
      }

      return isSuccessful;
    }

    //Dynamic downsizing in the remove method
    @Override
    public T remove(int givenPosition) {
        T result = null;

        if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
            result = array[givenPosition - 1];

            if (givenPosition < numberOfEntries) {
                removeGap(givenPosition);
            }

            numberOfEntries--;

            // Downsize the array if entries are less than 25% of capacity
            if (numberOfEntries > 0 && numberOfEntries < array.length / 4) {
                resize(array.length / 2);
            }
        }

        return result;
    }

      public T remove(T anEntry) {
          if (anEntry == null) {
              return null;
          }

          // Search for the entry
          for (int i = 0; i < numberOfEntries; i++) {
              if (anEntry.equals(array[i])) {
                  return remove(i + 1);
              }
          }

          // Entry not found
          return null;
      }
    private boolean isArrayFull(){
        return numberOfEntries == array.length;
    }

    public void doubleUp(){
        T[] oldArray = array;
        // make the current array pointer point to a new array
        array = (T[]) new Object[oldArray.length*2]; 
        for(int i=0; i<oldArray.length; i++)
            array[i] = oldArray[i];

    }

    @Override
    public void clear() {
      numberOfEntries = 0;
    }

    @Override
    public boolean replace(int givenPosition, T newEntry) {
      boolean isSuccessful = true;

      if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
        array[givenPosition - 1] = newEntry;
      } else {
        isSuccessful = false;
      }

      return isSuccessful;
    }

    @Override
    public T getEntry(int givenPosition) {
      T result = null;

      if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
        result = array[givenPosition - 1];
      }

      return result;
    }

    @Override
    public boolean contains(T anEntry) {
      boolean found = false;
      for (int index = 0; !found && (index < numberOfEntries); index++) {
        if (anEntry.equals(array[index])) {
          found = true;
        }
      }
      return found;
    }

    @Override
    public int getNumberOfEntries() {
      return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
      return numberOfEntries == 0;
    }

    @Override
    public boolean isFull() {
      return numberOfEntries == array.length;
    }

    @Override
    public String toString() {
      String outputStr = "";
      for (int index = 0; index < numberOfEntries; ++index) {
        outputStr += array[index] + "\n";
      }

      return outputStr;
    }


    private void makeRoom(int newPosition) {
      int newIndex = newPosition - 1;
      int lastIndex = numberOfEntries - 1;

      // move each entry to next higher index, starting at end of
      // array and continuing until the entry at newIndex is moved
      for (int index = lastIndex; index >= newIndex; index--) {
        array[index + 1] = array[index];
      }
    }


    private void removeGap(int givenPosition) {
      // move each entry to next lower position starting at entry after the
      // one removed and continuing until end of array
      int removedIndex = givenPosition - 1;
      int lastIndex = numberOfEntries - 1;

      for (int index = removedIndex; index < lastIndex; index++) {
        array[index] = array[index + 1];
      }
    }
    
    //remove all occurrences of an entry
    public int removeAll(T anEntry) {
        if (anEntry == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(array[i])) {
                remove(i + 1);
                i--; // Adjust index after removal
                count++;
            }
        }
        return count;
    }

    //swap elements at two positions
    public boolean swap(int position1, int position2) {
        if (position1 < 1 || position1 > numberOfEntries || 
            position2 < 1 || position2 > numberOfEntries) {
            return false;
        }

        T temp = array[position1 - 1];
        array[position1 - 1] = array[position2 - 1];
        array[position2 - 1] = temp;
        return true;
    }

    

    private void resize(int newCapacity) {
        T[] oldArray = array;
        array = (T[]) new Object[newCapacity];
        for (int i = 0; i < numberOfEntries; i++) {
            array[i] = oldArray[i];
        }
    }
}
