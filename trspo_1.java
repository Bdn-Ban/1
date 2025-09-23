import java.util.Random;

public class trspo_1 {
    private static final int TOTAL_POINTS = 1_000_000;

    public static void main(String[] args) throws InterruptedException {
        // Послідовний розрахунок
        long start = System.currentTimeMillis();
        double piSingle = calculatePiSingleThread(TOTAL_POINTS);
        long end = System.currentTimeMillis();
        System.out.printf("Single-thread: pi= %.6f, time = %d ms%n", piSingle, (end - start));

        // Багатопоточні варіанти
        int[] threadsCounts = {2, 4, 8, 16, 32, 64};
        for (int numThreads : threadsCounts) {
            start = System.currentTimeMillis();
            double piParallel = calculatePiMultiThread(TOTAL_POINTS, numThreads);
            end = System.currentTimeMillis();
            System.out.printf("%2d threads:   pi= %.6f, time = %d ms%n", numThreads, piParallel, (end - start));
        }
        System.out.printf("Pi= " + Math.PI);

    }

    // Послідовний метод
    private static double calculatePiSingleThread(int points) {
        Random random = new Random();
        int insideCircle = 0;
        for (int i = 0; i < points; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();
            if (x * x + y * y <= 1.0) {
                insideCircle++;
            }
        }
        return 4.0 * insideCircle / points;
    }

    // Паралельний метод
    private static double calculatePiMultiThread(int points, int numThreads) throws InterruptedException {
        MonteCarloWorker[] workers = new MonteCarloWorker[numThreads];
        int pointsPerThread = points / numThreads;

        for (int i = 0; i < numThreads; i++) {
            workers[i] = new MonteCarloWorker(pointsPerThread);
            workers[i].start();
        }

        int insideCircle = 0;
        for (int i = 0; i < numThreads; i++) {
            workers[i].join();
            insideCircle += workers[i].getInsideCircle();
        }

        return 4.0 * insideCircle / points;
    }

    // Потік-робітник
    private static class MonteCarloWorker extends Thread {
        private final int points;
        private int insideCircle = 0;

        public MonteCarloWorker(int points) {
            this.points = points;
        }

        @Override
        public void run() {
            Random random = new Random();
            int count = 0;
            for (int i = 0; i < points; i++) {
                double x = random.nextDouble();
                double y = random.nextDouble();
                if (x * x + y * y <= 1.0) {
                    count++;
                }
            }
            insideCircle = count;
        }

        public int getInsideCircle() {
            return insideCircle;
        }
    }
}
