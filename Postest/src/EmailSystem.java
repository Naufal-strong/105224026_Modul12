public class EmailSystem implements EmailNotif {

    @Override
    public void sendEmail(String message) {
        System.out.println("Email terkirim: " + message);
    }
}