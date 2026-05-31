public class LoadFile {

    public static void main(String[] args) {

        String filename = ".";

        CalculateFolderSize l = new CalculateFolderSize(filename);

        int runs = 20;
        long average = 0;

        for (int i = 0; i < runs; i++) {

            long startTime = System.nanoTime();
            l.returnSize();
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            average += duration;

        }

        average = average / runs;
        l.printInfo(average / 1000000);

    }
}
