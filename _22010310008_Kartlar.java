package _22010310008_Seyma_Akpinar;
import java.util.List;
public class _22010310008_Kartlar {
	
        private String isim;
	    private List<Integer> sayilar;

	    public _22010310008_Kartlar(String isim, List<Integer> sayilar) {
	        this.isim = isim;
	        this.sayilar = sayilar;
	    }

	    public String getIsim() {
	        return isim;
	    }

	    public List<Integer> getSayilar() {
	        return sayilar;
	    }

	    public boolean tamamlandiMi(List<Integer> cekilenSayilar) {
	        return cekilenSayilar.containsAll(sayilar);
	    }

	    @Override
	    public String toString() {
	        return isim + ": " + sayilar;
	    }}
	


