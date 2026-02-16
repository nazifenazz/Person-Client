import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class KisiMain {
    public static void main(String[] args) throws Exception {

        System.out.println("Sunucudan kisi bilgileri isteniyor");

        // Sunucudaki yeni kapımızı açıyoz
        HttpRequest istek = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:80/api/kisi/getir"))
                .GET() // Veri alacağımız için GET dedik
                .build();

        HttpClient istemci = HttpClient.newHttpClient();
        //TODO postsql tablo primary key  istek ve sonuc  sunucum yazcak sunucudan doldurdulcak içi sprigbootla veritabana baglanma

        // İsteği gönderip cevabı aldık  alıyoruz
        HttpResponse<String> cevap = istemci.send(istek, HttpResponse.BodyHandlers.ofString());

        // Ekrana basalım
        System.out.println("--- SUNUCUDAN GELEN NESNE ---");
        System.out.println(cevap.body());
        System.out.println("-----------------------------");
    }
}