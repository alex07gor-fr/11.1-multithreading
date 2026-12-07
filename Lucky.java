public class Lucky {

    static class LuckyThread extends Thread {
        private final int start;
        private final int end;

        private int count = 0;
        private final StringBuilder results = new StringBuilder();

        LuckyThread(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public void run() {
            for (int x = start; x < end; x++) {

                int firstSum =
                        (x / 100000) % 10 +
                        (x / 10000) % 10 +
                        (x / 1000) % 10;

                int secondSum =
                        (x / 100) % 10 +
                        (x / 10) % 10 +
                        x % 10;

                if (firstSum == secondSum) {
                    results.append(x).append('\n');
                    count++;
                }
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        LuckyThread t1 = new LuckyThread(1, 333334);
        LuckyThread t2 = new LuckyThread(333334, 666667);
        LuckyThread t3 = new LuckyThread(666667, 1000000);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.print(t1.results);
        System.out.print(t2.results);
        System.out.print(t3.results);

        int total = t1.count + t2.count + t3.count;

        System.out.println("Total: " + total);
    }
}
