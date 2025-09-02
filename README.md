# 📘 Spring Boot Dersleri Notları

Bu repo, izlediğim **Spring Boot kursu** sırasında tuttuğum notları ve örnek uygulamaları içermektedir.  
Amacım, hem kendi öğrenim sürecimi belgelemek hem de benzer şekilde Spring Boot öğrenmek isteyenlere faydalı bir kaynak sunmaktır. 🚀

---

## 📑 İçerik Başlıkları

### 1. Spring Boot Nedir?
- Spring ekosistemini kolaylaştıran bir framework’tür.
- Konfigürasyonları otomatikleştirir, hızlı geliştirme sağlar.
- **Microservice** mimarilerde yaygın olarak tercih edilir.

---

### 2. Maven Nedir?
- Java projeleri için **proje yönetim ve build aracı**dır.
- `pom.xml` dosyası ile bağımlılıkları yönetir.
- Spring Boot projelerinde varsayılan build aracı olarak kullanılır.

---

### 3. Spring Context ve Bean Kavramı
- **ApplicationContext** → Spring uygulamasının kalbidir.
- **Bean** → Spring tarafından yönetilen nesneler.
- `@Bean`, `@Component`, `@Service`, `@Repository` anotasyonları ile bean tanımlanabilir.

---

### 4.1. Bean Oluşturma
- **Bean** → Spring Container tarafından yönetilen nesnelerdir.  
- Spring uygulaması başladığında, `ApplicationContext` içerisine tanımlanan tüm bean’ler yüklenir ve yönetilir.
- Bean oluşturmanın farklı yolları vardır:
  1. **@Component Anotasyonu ile**  
     ```java
     @Component
     public class MyService {
         public String getMessage() {
             return "Merhaba Bean!";
         }
     }
     ```
     > Bu sınıf otomatik olarak Spring Container tarafından yönetilir.

  2. **@Bean Anotasyonu ile** (genellikle konfigürasyon sınıflarında kullanılır)  
     ```java
     @Configuration
     public class AppConfig {
         @Bean
         public RestTemplate restTemplate() {
             return new RestTemplate();
         }
     }
     ```
     > Burada `RestTemplate` nesnesi bir Bean olarak tanımlanır ve uygulama içinde kullanılabilir hale gelir.

  3. **@Service, @Repository, @Controller** gibi özel stereotype anotasyonlarla.  
     Bu anotasyonlar, sınıfın rolünü belirtir ve Spring tarafından otomatik taranarak bean olarak kaydedilir.

---

### 4.2. Dependency Injection
- **Dependency Injection (DI)**, bir sınıfın ihtiyaç duyduğu nesneleri (bağımlılıkları) **Spring Container** tarafından sağlama mekanizmasıdır.
- Böylece nesneler kendi bağımlılıklarını oluşturmaz, Spring tarafından kendilerine verilir. Bu yaklaşım:
  - Kodun test edilebilirliğini artırır.
  - Bağımlılıkları gevşek bağlar (**loose coupling**).
  - Uygulama mimarisini daha esnek hale getirir.

#### Kullanım Yöntemleri:

1. **@Autowired (Spring’e özgü)**
   - Spring, uygun bean’i otomatik olarak bulur ve enjekte eder.
   - Varsayılan olarak **byType** (türe göre) injection yapar.
   ```java
   @Service
   public class UserService {
       
       @Autowired
       private UserRepository userRepository;

       public void saveUser(User user) {
           userRepository.save(user);
       }
   }


### 5. REST API Nedir?
- **Representational State Transfer** mimarisine dayalı web servisleridir.
- JSON veya XML formatında veri alışverişi yapar.
- HTTP metodları kullanılır:
  - `GET` → Veri çekmek
  - `POST` → Veri eklemek
  - `PUT/PATCH` → Veri güncellemek
  - `DELETE` → Veri silmek

---

### 6. Katmanlı Mimari (Layered Architecture)
- **Controller Layer** → İstekleri karşılar.
- **Service Layer** → İş kuralları (business logic).
- **Repository/DAO Layer** → Veritabanı işlemleri.
- **Entity/Model Layer** → Veritabanı tablolarını temsil eden sınıflar.

---

### 7. MVC (Model-View-Controller)
- **Model** → Veri yapıları  
- **View** → Kullanıcıya gösterilen arayüz (HTML, JSON)  
- **Controller** → Model ve View arasındaki köprü  

---

### 8. Postman Kurulumu
- API testleri için kullanılan popüler bir araçtır.  
- `GET`, `POST`, `PUT`, `DELETE` gibi HTTP metodlarını kolayca test etmeye yarar.  
- Spring Boot REST API’leri test etmek için kullanılır.  

---

### 9. REST API ile GET İsteği
Örnek endpoint:
```java
@GetMapping("/hello")
public String hello() {
    return "Merhaba Spring Boot!";
}
