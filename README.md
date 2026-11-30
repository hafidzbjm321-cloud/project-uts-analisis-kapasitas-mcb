# project-uts-analisis-kapasitas-mcb
tugas pengganti uas membuat program analisis kapasitas mcb pada instalasi rumah
Nama : Noor Rizky Hafidz
NIM : 2609076048

Studi Kasus

Dalam sistem kelistrikan rumah, MCB berperan sebagai pelindung yang memutus aliran listrik ketika terjadi kelebihan beban atau korsleting. Sayangnya, penentuan ukuran MCB sering kali hanya berdasarkan asumsi, seperti memilih MCB yang lebih besar karena MCB sebelumnya sering mati. Namun, jika kapasitas MCB melebihi kemampuan penghantar arus (KHA) kabel, kabel tersebut dapat menjadi terlalu panas sebelum MCB bekerja, sehingga meningkatkan risiko kebakaran. Sebaliknya, MCB yang berukuran kecil cenderung membuat aliran listrik sering putus meskipun instalasi sebenarnya aman. Masalah inilah yang menjadi dasar dari pengembangan sistem analisis kapasitas MCB yang sederhana.

Sistem ini dioperasikan dalam bentuk program berbasis teks (konsol) yang dikembangkan menggunakan bahasa Java dan menyediakan menu-menu yang dapat dipilih oleh pengguna. Pada menu pertama, pengguna diharuskan untuk memasukkan daftar perangkat listrik beserta daya dan jumlah unitnya, selanjutnya memasukkan faktor daya (cos phi). Sistem akan menjumlahkan total daya, menghitung arus beban dengan rumus I = P / (V x cos phi) pada tegangan 220 V, melipatgandakannya dengan faktor aman 1,25, dan kemudian memilih ukuran MCB standar terkecil yang cukup. Pada menu kedua, pengguna diminta untuk memasukkan rating MCB yang telah terpasang, dan sistem akan menghitung persentase pembebanannya untuk menilai keadaan aman, waspada, atau overload, serta menghitung sisa daya yang masih bisa ditambahkan. Di menu ketiga, sistem membandingkan rating MCB dengan KHA kabel NYM (1,5 hingga 6 mm2) dan memberikan rekomendasi ukuran kabel minimal jika keduanya tidak sesuai. Di samping itu, semua input akan divalidasi agar program tidak mengalami kesalahan saat pengguna memasukkan huruf, angka nol, angka negatif, atau nilai di luar batas yang ditentukan.

Kekurangan dari sistem ini terletak pada asumsi yang masih terbatas pada instalasi satu fasa 220 V, serta nilai KHA kabel yang hanya menjadi patokan tanpa mempertimbangkan faktor penyesuaian seperti temperatur, jumlah kabel dalam satu jalur, dan metode pemasangan. Selain itu, sistem ini bergantung pada input manual sehingga hasilnya sangat tergantung pada akurasi data daya yang dimasukkan, dan belum mampu menyimpan data perhitungan. Meski demikian, sistem ini diharapkan membantu mahasiswa dan pengguna rumahan memahami konsep dasar kapasitas MCB secara terstruktur, dengan catatan perencanaan instalasi yang sesungguhnya tetap berpatokan pada PUIL dan teknisi berpengalaman.

Latar Belakang 

Listrik kini telah menjadi suatu keperluan utama dalam setiap rumah. Dengan semakin banyaknya perangkat elektronik seperti pendingin udara, lemari es, dan mesin pencuci, beban pada instalasi listrik semakin bertambah. Salah satu elemen yang berfungsi menjaga keamanan instalasi tersebut adalah Miniature Circuit Breaker (MCB), yang berfungsi sebagai pelindung otomatis yang memutuskan arus ketika terjadi beban berlebih atau hubungan singkat.
Dalam praktiknya, sering kali penilaian rating MCB dilakukan berdasarkan estimasi, bukan analisis mendalam. Banyak pengguna yang mengganti MCB dengan kapasitas lebih besar setelah sering mengalami trip, tanpa memeriksa kabel yang digunakan. Padahal, jika rating MCB terlalu tinggi dibandingkan dengan Kemampuan Hantar Arus (KHA) kabel, maka kabel dapat mengalami pemanasan berlebih sebelum MCB dapat memutuskan arus. Situasi ini dapat merusak isolasi kabel dan berpotensi memicu terjadinya kebakaran. Di sisi lain, penggunaan MCB yang terlalu kecil dapat menyebabkan listrik sering mati walaupun instalasi berada dalam kondisi aman, sehingga mengganggu kenyamanan penghuni.
Kendala ini bisa diselesaikan dengan melakukan perhitungan yang tepat. Arus beban dapat dihitung berdasarkan total daya perangkat dengan rumus I = P / (V × cos φ), kemudian dikalikan dengan faktor aman 1,25, dan disesuaikan dengan ukuran standar MCB. Rating MCB yang dipilih juga harus di bandingkan dengan KHA kabel untuk memastikan semua instalasi terlindungi. Namun, perhitungan secara manual bisa menjadi rumit bagi orang yang tidak berpengalaman, dan kesalahan dalam perhitungan atau penginputan data bisa mengarah pada keputusan yang keliru.
Berdasarkan hal itu, sebuah program untuk menganalisis kapasitas MCB telah dibuat yang menggunakan bahasa pemrograman Java berbasis konsol dengan tampilan menu yang sederhana. Program ini menangani perhitungan arus beban dan memberikan saran mengenai rating MCB; melakukan analisis terhadap kondisi MCB yang terpasang (aman, waspada, atau kelebihan beban) beserta sisa daya yang bisa ditambahkan; serta mengecek kecocokan MCB dengan kabel NYM berukuran dari 1,5 hingga 6 mm². Selain itu, program ini dilengkapi dengan fitur validasi input untuk menghindari kesalahan saat pengguna memasukkan huruf, nol, angka negatif, atau nilai yang melebihi batas, sehingga program dapat beroperasi dengan baik, tetap stabil selama digunakan, dan tidak terhenti secara tiba-tiba. Pengguna dapat memperoleh hasil analisis yang lebih mudah dipahami, akurat, dan cepat tanpa perhitungan manual yang rumit.
 
Algoritma 

1.	Mulai.
2.	Tampilkan menu utama yang berisi lima pilihan: hitung rekomendasi MCB, analisis MCB terpasang, cek kecocokan MCB dengan kabel, informasi program, dan keluar.
3.	Masukkan pilihan menu.
4.	Tentukan arah proses: pilihan 1 ke langkah 5, pilihan 2 ke langkah 17, pilihan 3 ke langkah 26, pilihan 4 ke langkah 38, pilihan 5 ke langkah 41, dan pilihan lainnya ke langkah 39.
5.	Masukkan jumlah jenis peralatan (antara 1 dan 20).
6.	Atur nilai awal i = 0 dan totalDaya = 0.
7.	Masukkan nama, daya per unit, dan jumlah unit peralatan.
8.	Tambahkan daya × unit ke totalDaya, lalu naikkan i sebesar 1.
9.	Jika i masih kurang dari jumlah peralatan, ulangi dari langkah 7.
10.	Masukkan faktor daya (cos phi).
11.	Hitung arus beban: arus = totalDaya / (220 × cos phi).
12.	Hitung arus desain: arusDesain = arus × 1,25.
13.	Pilih rating MCB standar terkecil yang nilainya tidak kurang dari arusDesain. Jika tidak ada yang memenuhi, mcb = -1.
14.	Tampilkan tabel peralatan beserta total daya dan hasil perhitungan arus.
15.	Jika mcb = -1, tampilkan pesan bahwa MCB tidak tersedia, lalu ke langkah 40.
16.	Jika tidak, tampilkan rating MCB dan kapasitas dayanya (mcb × 220 VA), lalu ke langkah 40.
17.	Masukkan total daya beban, cos phi, dan rating MCB yang terpasang.
18.	Hitung arus beban: arus = totalDaya / (220 × cos phi).
19.	Hitung persentase pembebanan: persen = (arus / MCB) × 100.
20.	Tampilkan arus, rating MCB, dan persentase pembebanan.
21.	Jika persen > 100, tampilkan status OVERLOAD, lalu ke langkah 40.
22.	Jika persen > 80, tampilkan status WASPADA, lalu ke langkah 40.
23.	Jika tidak, tampilkan status AMAN.
24.	Hitung sisa daya aman: (0,8 × MCB − arus) × 220 × cos phi.
25.	Tampilkan sisa daya aman, lalu ke langkah 40.
26.	Tampilkan daftar ukuran kabel: 1,5 mm², 2,5 mm², 4 mm², dan 6 mm².
27.	Masukkan pilihan ukuran kabel (1 sampai 4) dan rating MCB.
28.	Tetapkan KHA sesuai pilihan: 1 = 18 A, 2 = 25 A, 3 = 34 A, 4 = 44 A.
29.	Tampilkan ukuran kabel, KHA, dan rating MCB.
30.	Jika MCB ≤ KHA, tampilkan status COCOK, lalu ke langkah 40.
31.	Jika tidak, tampilkan status TIDAK COCOK (berbahaya).
32.	Jika MCB ≤ 18, sarankan kabel minimal 1,5 mm², lalu ke langkah 37.
33.	Jika MCB ≤ 25, sarankan kabel minimal 2,5 mm², lalu ke langkah 37.
34.	Jika MCB ≤ 34, sarankan kabel minimal 4 mm², lalu ke langkah 37.
35.	Jika MCB ≤ 44, sarankan kabel minimal 6 mm², lalu ke langkah 37.
36.	Jika tidak, sarankan kabel lebih dari 6 mm² atau turunkan rating MCB.
37.	Tampilkan saran kabel, lalu ke langkah 40.
38.	Tampilkan informasi program, lalu ke langkah 40.
39.	Tampilkan pesan kesalahan bahwa pilihan tidak valid, lalu ke langkah 40.
40.	Tampilkan perintah "Tekan Enter untuk lanjut", lalu kembali ke langkah 2.
41.	Tampilkan pesan penutup.
42.	Selesai.

<img width="1839" height="2112" alt="image" src="https://github.com/user-attachments/assets/595fe32b-5252-4f95-9a90-1871c0d5c1b4" />

