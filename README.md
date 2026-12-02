# Ahmad-Rafi-Hady
Latar Belakang

Resistor adalah salah satu komponen paling dasar dalam rangkaian elektronika. Fungsinya membatasi arus listrik, membagi tegangan, dan mengatur titik kerja komponen lain seperti transistor dan LED. Karena hampir semua rangkaian elektronik memakai resistor, kemampuan mengetahui nilai hambatannya dengan tepat menjadi keterampilan dasar di bidang Teknik Elektro.

Ukuran resistor biasanya sangat kecil, sehingga nilai hambatannya tidak dicetak dalam bentuk angka. Produsen menandainya dengan gelang warna, dengan standar kode warna yang umum digunakan secara internasional (IEC 60062). Pada resistor 4 gelang, gelang pertama dan kedua menunjukkan dua digit angka, gelang ketiga menunjukkan pengali, dan gelang keempat menunjukkan toleransi. Membaca kode ini secara manual sering membingungkan bagi pemula. Pembaca harus menghafal sepuluh warna angka, beberapa warna pengali, dan warna toleransi. Kesalahan membaca satu warna saja bisa menghasilkan nilai yang jauh berbeda dari yang sebenarnya. Contohnya, warna coklat dan merah pada gelang pengali berbeda sepuluh kali lipat. Kesalahan seperti ini dapat membuat rangkaian tidak bekerja sesuai rancangan atau bahkan merusak komponen.

Permasalahan tersebut dapat dibantu dengan program komputer. Dengan algoritma yang tepat, proses pembacaan kode warna bisa dilakukan secara otomatis. Program menerima warna tiap gelang, mengubahnya menjadi angka, menghitung nilai hambatan, lalu menampilkan hasilnya beserta rentang toleransinya. Proses ini menggunakan konsep dasar pemrograman, yaitu input, struktur data dictionary, percabangan, perulangan, dan fungsi.

Karena itu, studi kasus Sistem Penentuan Nilai Hambatan Resistor Berdasarkan Kode Warna Gelang dipilih sebagai penerapan algoritma dan pemrograman Python pada bidang Teknik Elektro. Studi kasus ini dirancang sederhana dengan resistor 4 gelang agar mudah dipahami, tetapi tetap mencakup konsep dasar pemrograman. Program yang dihasilkan diharapkan membantu pengguna membaca nilai resistor dengan cepat dan akurat.

Algoritma
1.	Mulai.
2.	Tampilkan judul program Sistem Penentuan Nilai Hambatan Resistor.
3.	Masukkan warna gelang pertama.
4.	Masukkan warna gelang kedua.
5.	Masukkan warna gelang ketiga.
6.	Masukkan warna gelang keempat.
7.	Tentukan nilai angka berdasarkan warna gelang pertama dan kedua.
8.	Tentukan nilai pengali berdasarkan warna gelang ketiga.
9.	Tentukan nilai toleransi berdasarkan warna gelang keempat.
10.	Periksa apakah semua warna gelang yang dimasukkan valid.
11.	Jika warna tidak valid, tampilkan pesan "Warna gelang tidak valid!".
12.	Jika warna valid, hitung nilai hambatan berdasarkan dua angka gelang pertama dikalikan nilai pengali.
13.	Hitung batas toleransi berdasarkan nilai hambatan dikalikan persentase toleransi, kemudian dibagi 100.
14.	Hitung nilai minimum dengan mengurangi nilai hambatan dengan batas toleransi.
15.	Hitung nilai maksimum dengan menambahkan nilai hambatan dengan batas toleransi.
16.	Tampilkan nilai hambatan, persentase toleransi, nilai minimum, dan nilai maksimum.
17.	Selesai.

Flowchart
<img width="768" height="1454" alt="image" src="https://github.com/user-attachments/assets/e51e65ae-bc8a-46b2-8197-6a1eb027eabc" />

