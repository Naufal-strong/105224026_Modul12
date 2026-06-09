public class RuteTidakDitemukanException extends Exception {
    private String kodeKereta;

    public RuteTidakDitemukanException(String pesan, String kodeKereta) {
        super(pesan);
        this.kodeKereta = kodeKereta;
    }

    public String getKodeKereta() {
        return kodeKereta;
    }
}