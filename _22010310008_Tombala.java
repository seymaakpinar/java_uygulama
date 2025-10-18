package _22010310008_Seyma_Akpinar;

import java.util.*;
public class _22010310008_Tombala {
	

	public class Tombala {
	    private List<_22010310008_Oyuncu> oyuncular;
	    private Set<Integer> cekilenSayilar;
	    private Random random;
	    private int toplamSayiHavuzu;

	    public Tombala(int toplamSayiHavuzu) {
	        this.oyuncular = new ArrayList<>();
	        this.cekilenSayilar = new HashSet<>();
	        this.random = new Random();
	        this.toplamSayiHavuzu = toplamSayiHavuzu;
	    }

	    public void oyuncuEkle( _22010310008_Oyuncu oyuncu) {
	        oyuncular.add(oyuncu);
	    }

	    public void oyunBaslat() {
	        boolean kazananVar = false;

	        System.out.println("Tombala başlıyor...");
	        System.out.println("===================");

	        while (!kazananVar) {
	            try {
	                Thread.sleep(500); // Her 0.5 saniyede bir sayı çek
	            } catch (InterruptedException e) {
	                System.out.println("Bekleme sırasında hata oluştu: " + e.getMessage());
	            }

	            int sayi = random.nextInt(toplamSayiHavuzu) + 1;
	            if (!cekilenSayilar.contains(sayi)) {
	                cekilenSayilar.add(sayi);
	                System.out.println("Çekilen sayı: " + sayi);

	                for ( _22010310008_Oyuncu oyuncu : oyuncular) {
	                    System.out.println("Durum: " + oyuncu.getIsim());
	                    for (_22010310008_Kartlar  kart : oyuncu.getKartlar()) {
	                        System.out.print(kart.getIsim() + ": ");
	                        boolean kartTamamlandi = true;

	                        for (int kartSayi : kart.getSayilar()) {
	                            if (cekilenSayilar.contains(kartSayi)) {
	                                System.out.print(kartSayi + "# ");
	                            } else {
	                                System.out.print(kartSayi + " ");
	                                kartTamamlandi = false;
	                            }
	                        }
	                        System.out.println();

	                        if (kartTamamlandi) {
	                            System.out.println("Kazanan: " + oyuncu.getIsim() + " (" + kart.getIsim() + ")");
	                            kazananVar = true;
	                            break;
	                        }
	                    }
	                    if (kazananVar) break;
	                }
	                System.out.println("-------------------");
	            }
	        }
	    }}}
	


