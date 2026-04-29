# Person Client

Bu projede Java ile basit bir client uygulaması yaptım.

Bu client uygulaması localhostta çalışan API projesine istek gönderiyor. Kullanıcı terminalden işlem yazıyor ve uygulama bu işlemi parçalayarak sunucuya gönderiyor.

Sunucu toplama çıkarma çarpma ve bölme işlemlerini yapıyor. Client tarafı da gelen sonucu ekrana yazdırıyor.

Bu projeyi Java ile HTTP isteği göndermeyi ve client server mantığını öğrenmek için hazırladım.

## Özellikler

- Terminalden matematik işlemi alma
- Boşlukları temizleme
- İşlemi parçalara ayırma
- Çarpma ve bölme önceliğini uygulama
- Toplama ve çıkarma işlemlerini sırayla yapma
- Localhosttaki API projesine istek gönderme
- Sunucudan gelen sonucu ekrana yazdırma
- Kişi bilgisi için ayrı istek gönderme
- Java HttpClient kullanma
- Maven projesi olarak çalışma

## Kullanılan Teknolojiler

- Java
- Maven
- HttpClient
- REST API
- JSON

## Projeyi Çalıştırma

Bu proje tek başına hesaplama yapmaz. Önce hesap makinesi API projesinin çalışıyor olması gerekir.

API projesi çalıştıktan sonra bu client projesi çalıştırılır.

Main dosyası matematik işlemi göndermek için kullanılır.

KisiMain dosyası kişi bilgisini sunucudan almak için kullanılır.

API adresi localhost üzerinden çalışır.

```txt
http://localhost
```

## Kullanım

Main dosyası çalıştırılınca terminale işlem yazılır.

Örnek işlem.

```txt
40-28*2+6/4
```

Program önce çarpma ve bölme işlemlerini çözer.

Sonra toplama ve çıkarma işlemlerini çözer.

Sonucu ekrana yazar.

## Proje Yapısı

```txt
src/
  main/
    java/
      Main.java
      KisiMain.java
pom.xml
```

## Dosyalar Kısaca

- Main java dosyası kullanıcıdan matematik işlemi alır
- Main java dosyası işlemi parçalara ayırır
- Main java dosyası API projesine istek gönderir
- Main java dosyası sonucu ekrana yazdırır
- KisiMain java dosyası kişi bilgisi için APIye istek gönderir
- pom xml dosyası Maven ayarlarını tutar

## Kısa Açıklama

Bu proje Java ile yazılmış basit bir client uygulamasıdır.

Hesaplama işlemlerini direkt kendi içinde yapmak yerine API projesine gönderir.

Bu yüzden client server mantığını göstermek için kullanılır.

Java HttpClient ile istek gönderme örneği vardır.
