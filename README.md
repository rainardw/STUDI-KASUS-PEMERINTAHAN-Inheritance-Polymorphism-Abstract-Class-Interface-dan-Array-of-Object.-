# STUDI-KASUS-PEMERINTAHAN-Inheritance-Polymorphism-Abstract-Class-Interface-dan-Array-of-Object.-
TUGAS PEMROGRAMAN BERBASIS OBJEK Eksplor contoh kasus dan diskusi berdua dengan teman dikelas tentang : Inheritance, Polymorphism, Abstract Class atau Interface, dan Array of Object. 
Struktur pemerintahan dalam program ini menggambarkan beberapa pejabat negara yang memiliki tanggung jawab dan peran yang berbeda-beda. Setiap pejabat memiliki kewajiban untuk bekerja dan membuat laporan, tetapi cara mereka melaksanakan kewajiban tersebut disesuaikan dengan jabatan masing-masing. Kelas abstrak Pejabat dijadikan sebagai dasar atau induk dari seluruh jabatan, sedangkan Presiden, Menteri, dan Gubernur merupakan kelas turunannya yang memiliki fungsi spesifik sesuai dengan perannya di pemerintahan. Selain itu, beberapa jabatan juga mengimplementasikan interface tertentu, seperti Keuangan untuk peran yang mengatur anggaran, dan Pertahanan untuk peran yang mengatur keamanan serta pertahanan negara.
1. Inheritance (Pewarisan)
Presiden, Menteri, dan Gubernur adalah turunan dari kelas abstrak Pejabat.
Masing-masing mewarisi atribut dan metode umum seperti nama, jabatan, bekerja(), dan laporan().

3. Polymorphism
Metode bekerja() dan laporan() di-override oleh setiap subclass, sehingga perilakunya berbeda tergantung jenis pejabat.

3. Abstract Class & Interface
Pejabat adalah kelas abstrak.
Interface Keuangan digunakan oleh kelas Menteri untuk mengatur anggaran.
Interface Pertahanan digunakan oleh kelas Presiden untuk mengelola pertahanan negara.

4. Overloading & Overriding
Menteri memiliki dua versi konstruktor (contoh overloading).
Semua subclass melakukan overriding pada metode abstrak bekerja() dan laporan().

5. Array of Object
Program menggunakan array Pejabat[] untuk menampung objek dari berbagai subclass, menunjukkan penerapan polymorphism pada struktur data.

<img width="866" height="385" alt="class diagram PBO" src="https://github.com/user-attachments/assets/809d96c6-7ac3-41ee-81c4-f0dff18f1533" />
