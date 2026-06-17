public class Main {

    public static void main(String[] args) {

        FileManager.loadAccounts();

        BackupThread bt =
                new BackupThread();

        bt.start();

        new LoginFrame();
    }
}