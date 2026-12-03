## Dokumentasi Tampilan & Operasi (Create dan Read)

### 1. Tampilan Awal
Menampilkan halaman utama aplikasi (`QuestAPI_0138`) saat pertama kali dijalankan ketika daftar data siswa di database masih kosong, dilengkapi tombol tambah (`+`) di pojok kanan bawah.

<img width="358" height="672" alt="tampilan awal" src="https://github.com/user-attachments/assets/916226e4-c95f-4261-836c-b8704702b5a3" />

### 2. Operasi CREATE
Halaman form **Tambah Siswa** untuk menginputkan data siswa baru (Nama Siswa, Alamat Siswa, dan Telpon Siswa) lalu menyimpannya ke database melalui endpoint `insertTM.php`.

<img width="358" height="672" alt="create" src="https://github.com/user-attachments/assets/e4f3e6dc-120e-4d1b-b769-16308d290c26" />

### 3. Operasi READ
Menampilkan seluruh daftar data siswa (`Danisha` dan `Haerin`) yang berhasil diambil dari database melalui endpoint `bacateman.php` ke halaman utama.

<img width="358" height="672" alt="read" src="https://github.com/user-attachments/assets/01ea17cb-f66e-4ace-b7f0-b7b5249a9424" />


## Lanjutan (Edit dan Delete)

### 1. Tampilan Awal
Menampilkan daftar awal data siswa yang berhasil dimuat dari database ke halaman utama (`Danisha` dan `Haerin`).

<img width="369" height="702" alt="hal awal" src="https://github.com/user-attachments/assets/694bdd53-9338-4216-9c1d-29d9eccad8c1" />


### 2. Operasi CREATE
Menambahkan dua data siswa baru (`Danielle` dan `Hyein`) sehingga seluruh daftar tampil pada halaman utama.

<img width="369" height="702" alt="create 2 data" src="https://github.com/user-attachments/assets/2395180f-f61f-4aad-9690-43c6fc7a04b8" />


### 3. Operasi EDIT
* **Halaman Detail Siswa:** Menampilkan informasi detail data `Danielle` sebelum diubah.
<img width="369" height="702" alt="edit 1" src="https://github.com/user-attachments/assets/951317e8-cb26-460f-8051-4bfdca12b50c" />


* **Form Edit Siswa:** Mengubah data `Danielle` menjadi `Danielle Marsh`, alamat `Seoul, South Korea`, dan nomor telepon `081234569999`.
<img width="369" height="702" alt="edit 2" src="https://github.com/user-attachments/assets/7f90797d-8299-401e-898b-686ca83228a0" />


* **Hasil Edit:** Data pada halaman utama berhasil diperbarui sesuai perubahan.
<img width="369" height="702" alt="hasil edit" src="https://github.com/user-attachments/assets/c846bdd9-9e63-40cb-8427-b520b3f52045" />


### 4. Operasi DELETE
* **Detail Data yang Dihapus:** Membuka halaman detail data `Hyein`.
<img width="369" height="702" alt="delete 1" src="https://github.com/user-attachments/assets/4e7faa56-2d3f-4286-bb25-57ffd91d2e46" />


* **Konfirmasi Hapus:** Menampilkan dialog konfirmasi sebelum menghapus data dari database.
<img width="369" height="702" alt="delete 2" src="https://github.com/user-attachments/assets/1474a14b-3c74-4b7e-b44f-0111770ef8eb" />


* **Hasil Hapus:** Data `Hyein` berhasil dihapus dan hilang dari daftar pada halaman utama.
<img width="369" height="702" alt="hasil delete" src="https://github.com/user-attachments/assets/645507ac-269e-4636-bbce-53018137ae2f" />
