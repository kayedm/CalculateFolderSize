import java.io.File;
import java.util.concurrent.RecursiveTask;

public class CalculateFolderSizeTask extends RecursiveTask<Long> {

    private File folder;
    private long totalBytes;

    public CalculateFolderSizeTask(File folder) {
        this.folder = folder;
    }

    protected Long compute() {

        File[] files = folder.listFiles();

        for(File file : files) {
            if(file.isDirectory()) {
                CalculateFolderSizeTask subTask = new CalculateFolderSizeTask(file);
                subTask.fork();
                totalBytes += subTask.join();
            } else {
                totalBytes += file.length();
            }
        }
        return totalBytes;
    }

    public void printInfo(long duration) {
        String formatrule = "%-20d %10d%n";
        System.out.printf("%-20s %10s%n", "Total Size (kb)", "Duration (ms)");
        System.out.println("-".repeat(31));
        System.out.printf(formatrule, totalBytes, duration);
    }

    //    public int returnFileSize(String fileName) {
//
//        int bytesRead;
//        int totalBytesRead = 0;
//
//        try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName))) {
//
//            byte[] buffer = new byte[8192];
//
//            while((bytesRead = bis.read(buffer)) != -1) {
//                totalBytesRead += bytesRead;
//            }
//
//
//        } catch(IOException e) {
//          // e.printStackTrace();
//        }
//
//        return totalBytesRead;
//    }


}
