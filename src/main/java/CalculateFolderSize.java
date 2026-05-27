import java.io.File;

public class CalculateFolderSize {

    File[] files;
    long totalBytes;
    long duration;

    public CalculateFolderSize(String folderPath) {

        File directory = new File(folderPath);
        this.files = directory.listFiles();

        long startTime = System.nanoTime();

        calculateSize(files);

        long endTime = System.nanoTime();
        duration = endTime - startTime;

        printInfo();

    }

    public void calculateSize(File[] files) {

        for(File file : files) {
            if(file.isDirectory()) {
                File[] curDir = new File(file.getPath()).listFiles();
                calculateSize(curDir);
            } else {
                long size = file.length();
                System.out.println(file.getName() + " " + size);
                totalBytes += size;
            }
        }
    }

    public void printInfo() {
        System.out.println("Total Size (Bytes) : " + totalBytes);
        System.out.println("Duration: " + duration);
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
