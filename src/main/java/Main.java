import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner klavye = new Scanner(System.in);
        System.out.println("İşlemi girin (Örnek  40-28*2+6/4): ");
        String ifade = klavye.nextLine().replace(" ", ""); // Boşlukları siler

        // Metni sayılara ve  +,-,*,/ göre parçalara ayırır
        List<String> parcalar = new ArrayList<>(Arrays.asList(ifade.split("(?=[-+*/])|(?<=[-+*/])")));

        //İşlem önceliği için önce Çarpma ve Bölmeleri yapıyor
        for (int i = 0; i < parcalar.size(); i++) {
            if (parcalar.get(i).equals("*") || parcalar.get(i).equals("/")) {
                String kapı = parcalar.get(i).equals("*") ? "/api/carp" : "/api/bol";
                // İşlemin solundaki ve sağındaki sayıları sunucuya göndermek için hazırlar
                String json = "{\"sayiListesi\": [" + parcalar.get(i-1) + "," + parcalar.get(i+1) + "]}";

                // Sunucuya sorup sonucu alıyor
                String cevap = sunucuyaSor(kapı, json);

                // Listeyi güncelliyor ve  İşlemi silip yerine sonucu yazıyoruz
                parcalar.set(i - 1, cevap);
                parcalar.remove(i);
                parcalar.remove(i);
                i--; // Liste kısaldığı için imleci geri alıyor
            }
        }

        //Kalan Toplama ve Çıkarma işlemlerini yapıyor
        double sonuc = Double.parseDouble(parcalar.get(0));
        for (int i = 1; i < parcalar.size(); i += 2) {
            String kapı = parcalar.get(i).equals("+") ? "/api/topla" : "/api/cikar";
            String json = "{\"sayiListesi\": [" + sonuc + "," + parcalar.get(i+1) + "]}";

            String cevap = sunucuyaSor(kapı, json);
            sonuc = Double.parseDouble(cevap);
        }

        System.out.println("-------------------------");
        System.out.println("HESAPLAMA SONUCU: " + sonuc);
        System.out.println("-------------------------");
    }

    // İnternet üzerinden sunucuya istek atan yardımcı metod
    public static String sunucuyaSor(String yol, String json) throws Exception {
        HttpClient istemci = HttpClient.newHttpClient();
        HttpRequest istek = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:80" + yol)) // Portu 80 yapmıştık
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        return istemci.send(istek, HttpResponse.BodyHandlers.ofString()).body();
    }
}