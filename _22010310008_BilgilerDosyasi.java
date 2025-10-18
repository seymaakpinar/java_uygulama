package _22010310008_Seyma_Akpinar;
import java.io.*;
import java.util.*;
public class _22010310008_BilgilerDosyasi {
	

	
	    public static Map<String, List<String>> kisilerVeKartlari = new HashMap<>();
	    public static Map<String, List<Integer>> kartlar = new HashMap<>();

	    public static void bilgilerOku(String dosyaAdi) {
	        try (BufferedReader br = new BufferedReader(new FileReader(dosyaAdi))) {
	            String line;
	            boolean kartBolumu = false;

	            while ((line = br.readLine()) != null) {
	                line = line.trim();

	                if (line.isEmpty()) continue;

	                if (line.equalsIgnoreCase("Kartlar:")) {
	                    kartBolumu = true;
	                    continue;
	                }

	                if (!kartBolumu) {
	                    if (line.startsWith("Kişiler:")) continue;

	                    String[] parts = line.split(":");
	                    String oyuncuAdi = parts[0].trim();
	                    List<String> kartListesi = Arrays.asList(parts[1].split(","));
	                    kisilerVeKartlari.put(oyuncuAdi, temizleVeListeyeCevir(kartListesi));
	                } else {
	                    String[] parts = line.split(":");
	                    String kartAdi = parts[0].trim();
	                    List<Integer> sayilar = temizleVeListeyeCevirSayilar(Arrays.asList(parts[1].split(",")));
	                    kartlar.put(kartAdi, sayilar);
	                }
	            }
	        } catch (IOException e) {
	            System.out.println("Dosya okunamadı: " + e.getMessage());
	        }
	    }

	    private static List<String> temizleVeListeyeCevir(List<String> girdi) {
	        List<String> temiz = new ArrayList<>();
	        for (String s : girdi) {
	            temiz.add(s.trim());
	        }
	        return temiz;
	    }

	    private static List<Integer> temizleVeListeyeCevirSayilar(List<String> girdi) {
	        List<Integer> temiz = new ArrayList<>();
	        for (String s : girdi) {
	            temiz.add(Integer.parseInt(s.trim()));
	        }
	        return temiz;
	    }
	}


