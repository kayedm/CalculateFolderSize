import java.io.File;
import java.util.concurrent.ForkJoinPool;

public class LoadFile {

    public static void main(String[] args) {

       String filename = ".";

       File folder = new File(filename);

       CalculateFolderSizeTask task = new CalculateFolderSizeTask(folder);

       long startTime = System.nanoTime();

       try(ForkJoinPool pool = new ForkJoinPool()) {
           pool.invoke(task);
       }

       long endTime = System.nanoTime();

       long duration = endTime - startTime;

       task.printInfo(duration / 1000000);
    }
}
