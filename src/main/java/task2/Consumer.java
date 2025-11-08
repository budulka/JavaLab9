package task2;

public class Consumer implements Runnable {
    private final CycleBuffer transfer;
    private final CycleBuffer destination;
    private final int number;
    public Consumer(CycleBuffer transfer, CycleBuffer destination, int number) {
        this.transfer =  transfer;
        this.destination = destination;
        this.number = number;
    }

    @Override
    public void run() {
        while (true) {
            try {
                String item = transfer.get();
                destination.put(" Потік " + this.number + " переклав повідомлення" + item);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
