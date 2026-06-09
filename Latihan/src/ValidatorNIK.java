public class ValidatorNIK implements ValidatorPenumpang {

    @Override
    public void validasi(String nik)
            throws DataPenumpangTidakValidException {

        if (nik.length() != 16) {
            throw new DataPenumpangTidakValidException(
                "NIK harus 16 digit!", nik);
        }

        for (char c : nik.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new DataPenumpangTidakValidException(
                    "NIK hanya boleh angka!", nik);
            }
        }
    }
}