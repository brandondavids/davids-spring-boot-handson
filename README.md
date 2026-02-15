# Spring Boot Practice

## Latihan 1
### Eksperimen 1: Singleton
- HashCode di `OrderService`: 598049166
- HashCode di `UserService`: 598049166
- Kesimpulan: HashCode sama, yang berarti keduanya mendapat objek `NotificationService` yang **sama**. Ini membuktikan bahwa default scope Bean adalah **Singleton**.

### Eksperimen 2: Dua Implementasi
- Error message: 
```
FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':com.example.spring_di_lab.SpringDiLabApplication.main()'.
> Process 'command 'C:\Users\MyBook Hype AMD\.jdks\openjdk-25.0.1\bin\java.exe'' finished with non-zero exit value 1
```
- Setelah @Primary: Notification type yang terpakai adalah `EMAIL`

### Eksperimen 3: Tanpa @Service
- Error message:
```
FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':com.example.spring_di_lab.SpringDiLabApplication.main()'.
> Process 'command 'C:\Users\MyBook Hype AMD\.jdks\openjdk-25.0.1\bin\java.exe'' finished with non-zero exit value 1
```
- Kesimpulan: Tanpa annotation `@Service`, Spring **tidak mengenali** class tersebut sebagai Bean, sehingga tidak bisa di-inject ke class lain.

### Pertanyaan Refleksi
1. **Apa yang dilakukan `@SpringBootApplication` saat aplikasi dijalankan?** \
   `@SpringBootApplication` menggabungkan konfigurasi utama, mengaktifkan auto-configuration, dan memulai component scanning sehingga konteks Spring dibuat saat aplikasi dijalankan.
2. **Kenapa kita pakai interface `NotificationService` alih-alih langsung pakai `EmailNotificationService`?** \
   Kita pakai interface NotificationService supaya kode jadi fleksibel, mudah diuji, dan implementasinya bisa diganti tanpa mengubah pemanggil.
3. **Jika kamu punya 100 class Service, apakah kamu perlu wiring manual di `main()` seperti di Week 0? Kenapa?** \
   Tidak perlu wiring manual karena Spring Boot otomatis melakukan component scanning dan autowiring untuk bean-bean Service.
4. **Apa yang terjadi jika kamu menaruh sebuah `@Service` class di package `com.other.package` yang berbeda dari main class?** \
   Jika @Service berada di package di luar package main, Spring default tidak akan menemukan bean tersebut.

## Latihan 2
### Eksperimen 1: Tabel Perbandingan Profile
| Konfigurasi     | Default           | Dev                 | Prod              |
|-----------------|-------------------|---------------------|-------------------|
| Port            | 8080              | 8081                | 80                |
| Greeting Prefix | "Selamat datang"  | "Hai (DEV MODE)"    | "Selamat datang"  |
| Dark mode       | false             | true                | false             |
| Admin email     | admin@example.com | dev-admin@localhost | admin@company.com | 
| Log level       | DEBUG             | DEBUG               | INFO              |

### Eksperimen 2: Default Value
- Error message:
```
Caused by: org.springframework.util.PlaceholderResolutionException: Could not resolve placeholder 'app.notification.max-retry' in value "${app.notification.max-retry}"
```
- Nilai maxRetry setelah menambahkan @Value: 5 \

**Kesimpulan**: Jika property tidak ada dan tidak ada default value, Spring akan error. Solusinya adalah menambahkan @Value atau value property nya secara langsung.

### Eksperimen 3: Logging Level
Di DEV, apakah log.debug() tercetak? [Ya/**Tidak**] \
Di PROD, apakah log.debug() tercetak?  [**Ya**/Tidak]

**Kesimpulan**: Log level mengontrol visibility. Di production kita set level lebih tinggi (WARN/ERROR) agar dapat melihat proses di balik layar.

### Eksperimen 4: StoreInfoService
-(kode sudah di src/)

### Pertanyaan Refleksi
1. **Apa keuntungan menyimpan konfigurasi di `application.properties` dibanding hardcode di Java?** \
   Menyimpan konfigurasi di application.properties membuat aplikasi lebih fleksibel karena bisa diubah tanpa mengubah dan compile ulang kode Java.
2. **Kenapa profile berguna di dunia kerja nyata? Berikan contoh skenario.** \
   Profile berguna untuk membedakan konfigurasi antara environment seperti dev dan production, misalnya database lokal di dev dan database server di production.
3. **Apa bedanya `logging.level.root=INFO` dan `logging.level.com.example=DEBUG`?** \
   logging.level.root=INFO mengatur semua log minimal INFO, sedangkan logging.level.com.example=DEBUG hanya membuat package itu menampilkan log sampai DEBUG.
4. **Mengapa di production kita tidak pakai log level DEBUG?** \
   Di production kita tidak pakai DEBUG karena terlalu banyak log dan bisa membocorkan informasi sensitif.
5. **Jika ada property yang sama di `application.properties` dan `application-dev.properties`, yang mana yang menang saat profile dev aktif?** \
   Jika profile dev aktif, maka property di application-dev.properties yang akan digunakan dan menimpa yang di application.properties.