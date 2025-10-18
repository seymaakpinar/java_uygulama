package _22010310008_Seyma_Akpinar;
import java.util.ArrayList;
import java.util.List;
public class _22010310008_Oyuncu {
	
	    private String isim;
	    private List<_22010310008_Kartlar> kartlar;

	    public  _22010310008_Oyuncu (String isim) {
	        this.isim = isim;
	        this.kartlar = new ArrayList<>();
	    }

	    public String getIsim() {
	        return isim;
	    }

	    public List<_22010310008_Kartlar > getKartlar() {
	        return kartlar;
	    }

	    public void kartEkle(_22010310008_Kartlar  kart) {
	        kartlar.add(kart);
	    }

	    public boolean kazandiMi(List<Integer> cekilenSayilar) {
	        for (_22010310008_Kartlar  kart : kartlar) {
	            if (kart.tamamlandiMi(cekilenSayilar)) {
	                return true;
	            }
	        }
	        return false;
	    }

	    @Override
	    public String toString() {
	        StringBuilder sb = new StringBuilder();
	        sb.append(isim).append(":\n");
	        for (_22010310008_Kartlar  kart : kartlar) {
	            sb.append(kart).append("\n");
	        }
	        return sb.toString();
	    }
	}


