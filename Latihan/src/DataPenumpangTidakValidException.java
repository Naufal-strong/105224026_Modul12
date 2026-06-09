public class DataPenumpangTidakValidException extends RuntimeException {
    private String nik;

    public DataPenumpangTidakValidException(String pesan, String nik) {
        super(pesan);
        this.nik = nik;
    }

    public String getNik() {
        return nik;
    }
}