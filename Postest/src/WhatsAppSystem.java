public class WhatsAppSystem implements WhatsAppNotif {

    @Override
    public void sendWhatsApp(String message) {
        System.out.println("WhatsApp terkirim: " + message);
    }
}