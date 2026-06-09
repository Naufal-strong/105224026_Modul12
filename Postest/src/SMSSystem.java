public class SMSSystem implements SMSNotif {

    @Override
    public void sendSMS(String message) {
        System.out.println("SMS terkirim: " + message);
    }
}