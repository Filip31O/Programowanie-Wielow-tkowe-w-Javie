public class Main {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new FileDownloader("plik1.zip"));
        Thread t2 = new Thread(new FileDownloader("plik2.mp4"));
        Thread t3 = new Thread(new FileDownloader("plik3.pdf"));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Wszystkie pliki gotowe!");
    }
}
