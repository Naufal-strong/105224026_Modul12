import java.util.HashMap;
import java.util.Map;

public class RepositoryKeretaImpl implements RepositoryKereta {

    private Map<String, Kereta> daftarKereta;

    public RepositoryKeretaImpl() {
        daftarKereta = new HashMap<>();

        daftarKereta.put( "K01", new Kereta( "K01", "Argo Bromo", "JKT - SBY",50));

        daftarKereta.put( "K02",new Kereta("K02", "Parahyangan","JKT - BDG",15));
    }

    @Override
    public Kereta cariKereta(String kodeKereta) {
        return daftarKereta.get(kodeKereta.toUpperCase());
    }
}