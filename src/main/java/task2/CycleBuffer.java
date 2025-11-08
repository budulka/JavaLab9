package task2;

public class CycleBuffer {
    String[] buffer;
    private int start = 0;
    private int end = 0;
    private final int size;
    private int count = 0;


    public CycleBuffer(int cap) {
        this.buffer = new String[cap];
        this.size = cap;
    }

    public synchronized void put(String item) throws InterruptedException {
        while (count == size) {
            wait();
        }
        buffer[end] = item;
        end = (end + 1) % size;
        count++;
        notifyAll();
    }

    public synchronized String get() throws InterruptedException {
        while (count == 0) {
            wait();
        }
        String item = buffer[start];
        buffer[start] = null;
        start = (start + 1) % size;
        count--;
        notifyAll();
        return item;
    }



}
