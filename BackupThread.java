public class BackupThread extends Thread {

    public void run() {

        while(true) {

            try {

                FileManager.saveAccounts(
                        BankData.bank.getAccounts());

                System.out.println(
                        "Auto Backup Completed");

                Thread.sleep(30000);

            }
            catch(Exception e) {

                e.printStackTrace();
            }
        }
    }
}