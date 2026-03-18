import java.util.Random;

class FileDownloader implements Runnable {
    private String fileName;
    private Random random = new Random();

    public FileDownloader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        System.out.println("Start pobierania: " + fileName);

        try {
            int downloadTime = 1000 + random.nextInt(2000);
            Thread.sleep(downloadTime);
        } catch (InterruptedException e) {
            System.out.println("Pobieranie przerwane: " + fileName);
            Thread.currentThread().interrupt(); // dobra praktyka
        }

        System.out.println("Zakończono pobieranie: " + fileName);
    }
}