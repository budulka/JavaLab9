package task2;

public class Producer implements Runnable {
    private CycleBuffer cycleBuffer;
    private int number;

    public Producer(CycleBuffer cycleBuffer, int number) {
        this.cycleBuffer = cycleBuffer;
        this.number = number;
    }

    @Override
    public void run() {
        while (true) {
            try {
                cycleBuffer.put(" Потік " + this.number +  " передав повідомлення.");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

