public class Main {

    public static void main(String[] args) {

        RepositoryKereta repository = new RepositoryKeretaImpl();
        ValidatorPenumpang validator = new ValidatorNIK();
        FormatterStruk formatter = new StrukTeks();

        SistemReservasi sistem = new SistemReservasi(
            repository,
            validator,
            formatter
        );

        try {
            sistem.pesanTiket("K01", "1234567890123456","John",2
            );
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}