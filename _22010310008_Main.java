package _22010310008_Seyma_Akpinar;
import java.util.*;
import java.io.File;
import java.io.IOException;
public class _22010310008_Main {
	
	import _22010310008_Seyma_Akpinar._22010310008_Tombala.Tombala;

	public static void main(String[] args) throws IOException{
		
		boolean b1;
		File f=new File("C:\\Users\\seyma_mw8nu2r\\Desktop");
		b1=f.createNewFile();
		
		_22010310008_BilgilerDosyasi.bilgilerOku("bilgiler.txt");

       
        Tombala oyun = new Tombala(20);

        for (Map.Entry<String, List<String>> entry : _22010310008_BilgilerDosyasi.kisilerVeKartlari.entrySet()) {
        	_22010310008_Oyuncu oyuncu = new _22010310008_Oyuncu(entry.getKey());
            for (String kartAdi : entry.getValue()) {
                List<Integer> kartSayilari = _22010310008_BilgilerDosyasi.kartlar.get(kartAdi);
                oyuncu.kartEkle(new _22010310008_Kartlar(kartAdi, kartSayilari));
            }
            oyun.oyuncuEkle(oyuncu);
        }

        
		
		        final int TOTAL_NUMBERS = 20;       
		        final int NUMBERS_PER_CARD = 5;    
		        final int TOTAL_PLAYERS = 3;        
		        final int CARDS_PER_PLAYER = 2;     

		        Tombala oyunn = new Tombala(TOTAL_NUMBERS);

		       
		        List<Integer> numbersPool = new ArrayList<>();
		        for (int i = 1; i <= TOTAL_NUMBERS; i++) {
		            numbersPool.add(i);
		        }

		       
		        for (int i = 1; i <= TOTAL_PLAYERS; i++) {
		        	_22010310008_Oyuncu oyuncu = new _22010310008_Oyuncu("Oyuncu-" + i);
		            for (int j = 1; j <= CARDS_PER_PLAYER; j++) {
		                Collections.shuffle(numbersPool);
		                List<Integer> kartSayilari = new ArrayList<>(numbersPool.subList(0, NUMBERS_PER_CARD));
		                Collections.sort(kartSayilari);
		                _22010310008_Kartlar kart = new _22010310008_Kartlar("kart-" + ((i - 1) * CARDS_PER_PLAYER + j), kartSayilari);
		                oyuncu.kartEkle(kart);
		            }
		            oyun.oyuncuEkle(oyuncu);
		        }

		        
		        oyunn.oyunBaslat();
		    }
		


