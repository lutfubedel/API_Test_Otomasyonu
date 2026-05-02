# 🧪 API Test Otomasyonu

> REST API'lerini otomatik olarak test etmek için **Rest Assured**, **JUnit 5** ve **Hamcrest** kullanılarak geliştirilmiş Java tabanlı bir API test otomasyon projesi.

[![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red?style=flat-square&logo=apachemaven)](https://maven.apache.org/)
[![Rest Assured](https://img.shields.io/badge/RestAssured-5.4.0-green?style=flat-square)](https://rest-assured.io/)
[![JUnit](https://img.shields.io/badge/JUnit-5.10.2-blue?style=flat-square&logo=junit5)](https://junit.org/junit5/)

---

## 📌 Proje Hakkında

Bu proje, [Reqres.in](https://reqres.in/) sahte REST API'si üzerinde çeşitli HTTP isteklerini (GET, POST vb.) otomatik olarak test etmek amacıyla oluşturulmuştur. Proje; API yanıtlarının doğru HTTP durum kodu döndürüp döndürmediğini, yanıt gövdesindeki alanların beklenen değerlere sahip olup olmadığını ve yanıt süresinin kabul edilebilir sınırlar içinde kalıp kalmadığını doğrular.

### 🎯 Temel Amaçlar

- REST API uç noktalarını otomatik ve tekrarlanabilir biçimde test etmek
- HTTP durum kodlarını, yanıt gövdesi alanlarını ve yanıt sürelerini doğrulamak
- Okunabilir ve sürdürülebilir test senaryoları yazmak
- Java ekosistemindeki standart test araçları (Rest Assured + JUnit 5) ile uyumlu bir altyapı kurmak

---

## 🛠️ Kullanılan Teknolojiler

| Teknoloji                  | Sürüm  | Amaç                                                                           |
| -------------------------- | ------ | ------------------------------------------------------------------------------ |
| **Java**                   | 17     | Proje dili                                                                     |
| **Maven**                  | 3.x    | Proje yönetimi ve bağımlılık yönetimi                                          |
| **Rest Assured**           | 5.4.0  | HTTP istekleri göndermek ve yanıtları doğrulamak için ana test kütüphanesi     |
| **JUnit Jupiter (API)**    | 5.10.2 | Test senaryolarını yazmak için (`@Test`, `@BeforeAll` vb.)                     |
| **JUnit Jupiter (Engine)** | 5.10.2 | Test senaryolarını çalıştırmak için                                            |
| **Hamcrest**               | 2.2    | JSON yanıt gövdesindeki değerleri esnek biçimde eşleştirmek ve doğrulamak için |

---

## 📂 Dizin Yapısı

```
API_Test_Otomasyonu/
│
├── document/                          # Proje sunumu ve dokümantasyon dosyaları
│   ├── sunum.pdf                      # Proje tanıtım sunumu (PDF)
│   └── sunum.pptx                     # Proje tanıtım sunumu (PowerPoint)
│
├── src/
│   ├── main/
│   │   ├── java/                      # (Henüz boş - gelecekteki yardımcı sınıflar için)
│   │   └── resources/                 # (Henüz boş - uygulama kaynakları için)
│   │
│   └── test/
│       ├── java/
│       │   └── api/
│       │       └── tests/
│       │           └── ReqresApiTest.java   # ✅ Ana test sınıfı
│       └── resources/                 # (Test kaynakları için ayrılmış)
│
├── target/                            # Maven tarafından derlenen çıktılar (git'e dahil değil)
│
├── .classpath                         # Eclipse IDE proje sınıf yolu yapılandırması
├── .gitattributes                     # Git öznitelik ayarları
├── .gitignore                         # Git tarafından takip edilmeyecek dosyalar
├── .project                           # Eclipse IDE proje tanımlama dosyası
├── LICENSE                            # Proje lisansı
├── pom.xml                            # Maven proje yapılandırması ve bağımlılıklar
└── README.md                          # Bu dosya
```

---

## 🧪 Test Senaryoları

Tüm testler `src/test/java/api/tests/ReqresApiTest.java` dosyasında bulunmaktadır. Test hedef API'si olarak `https://reqres.in/api` adresi kullanılmaktadır.

### `getSingleUserTest` — Tekil Kullanıcı Getir (GET)

**Endpoint:** `GET /users/2`

| Doğrulama         | Beklenen Değer |
| ----------------- | -------------- |
| HTTP Durum Kodu   | `200 OK`       |
| Yanıt Süresi      | `< 2000 ms`    |
| `data.id`         | `2`            |
| `data.first_name` | `"Janet"`      |

---

### `createUserPostTest` — Yeni Kullanıcı Oluştur (POST)

**Endpoint:** `POST /users`

**İstek Gövdesi:**

```json
{
  "name": "Lütfü",
  "job": "Engineer"
}
```

| Doğrulama       | Beklenen Değer  |
| --------------- | --------------- |
| HTTP Durum Kodu | `201 Created`   |
| Yanıt Süresi    | `< 2000 ms`     |
| `name`          | `"Lütfü"`       |
| `job`           | `"Engineer"`    |
| `id`            | `null olmamalı` |

---

## ⚙️ Kurulum ve Çalıştırma

### Gereksinimler

- **Java 17** veya üzeri (`java -version` ile kontrol edin)
- **Maven 3.x** veya üzeri (`mvn -version` ile kontrol edin)
- İnternet bağlantısı (reqres.in API'sine erişim için)

### Adımlar

**1. Repoyu klonlayın:**

```bash
git clone https://github.com/lutfubedel/API_Test_Otomasyonu.git
cd API_Test_Otomasyonu
```

**2. Bağımlılıkları indirin ve testleri çalıştırın:**

```bash
mvn test
```

**3. Yalnızca belirli bir test sınıfını çalıştırmak için:**

```bash
mvn test -Dtest=ReqresApiTest
```

**4. Yalnızca belirli bir test metodunu çalıştırmak için:**

```bash
mvn test -Dtest=ReqresApiTest#getSingleUserTest
```

---

## 🏗️ Mimari ve Tasarım

Proje, standart bir **Maven + JUnit 5 + Rest Assured** test mimarisi üzerine kurulmuştur. Test sınıfının yapısı şu şekildedir:

```
@BeforeAll  →  RestAssured.baseURI ayarlanır (https://reqres.in/api)
    │
    ├── @Test getSingleUserTest()
    │       given()  →  Header + Log
    │       when()   →  GET /users/2
    │       then()   →  StatusCode + Time + Body doğrulama
    │
    └── @Test createUserPostTest()
            given()  →  Header + ContentType + Body + Log
            when()   →  POST /users
            then()   →  StatusCode + Time + Body doğrulama
```

**Rest Assured'ın given-when-then akışı**, BDD (Davranış Odaklı Geliştirme) tarzında okunabilir test senaryoları yazmayı sağlar.

---

## 📈 Gelecekteki Geliştirmeler

- [ ] Daha fazla endpoint için test senaryoları eklenmesi (PUT, DELETE, PATCH)
- [ ] Test verilerinin dışarıdan parametrize edilmesi (Data-Driven Testing)
- [ ] Allure veya ExtentReports ile detaylı test raporlama
- [ ] API anahtarının ortam değişkeninden okunması
- [ ] CI/CD entegrasyonu (GitHub Actions)

---

## 📄 Lisans

Bu proje [MIT Lisansı](LICENSE) altında lisanslanmıştır.

---

## 👤 Geliştirici

**Lütfü Bedel**

- GitHub: [@lutfubedel](https://github.com/lutfubedel)
