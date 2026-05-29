public class LoadFile {

    public static void main(String[] args) {

       String filename = ".";

       long startTime = System.nanoTime();

       CalculateFolderSize l = new CalculateFolderSize(filename);

       long endTime = System.nanoTime();

       long duration = endTime - startTime;

       l.printInfo(duration / 1000000);

    }
}
