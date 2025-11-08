package task2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CycleBuffer cycleBuffer = new CycleBuffer(20);
        CycleBuffer cycleBuffer2 = new CycleBuffer(20);
        for (int i = 0; i < 5; i++) {
            Producer produce = new Producer(cycleBuffer, i);
            Thread producer = new Thread(produce);
            producer.setDaemon(true);
            producer.start();
        }
        for (int i = 0; i < 2; i++) {
            Consumer consumer = new Consumer(cycleBuffer, cycleBuffer2, i);
            Thread thread = new Thread(consumer);
            thread.setDaemon(true);
            thread.start();
        }
        printBuffer(cycleBuffer2);


    }
    public static synchronized void printBuffer(CycleBuffer cycleBuffer) throws InterruptedException {
        int count = 0;
        while (count < 100) {
            count++;
            System.out.println(count + cycleBuffer.get());
        }
    }
}
