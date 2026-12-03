# PediaAnesth Calculator

Aplikasi Android offline untuk estimasi berat badan pediatrik dan perhitungan perkiraan volume darah.

## Fitur
- Input usia dalam hari, bulan, atau tahun (1 hari–16 tahun).
- Memasukkan berat badan aktual bila tersedia.
- Estimasi berat usia: neonatus <1 bulan memakai patokan kasar 3,5 kg; 1–12 bulan APLS; 1–5 tahun APLS; 6–12 tahun Luscombe & Owens.
- Usia >12–16 tahun mewajibkan berat aktual, karena rumus usia tunggal tidak cukup andal.
- EBV default: neonatus <28 hari 90 mL/kg; bayi 28 hari–<1 tahun 80 mL/kg; anak 1–12 tahun 75 mL/kg; remaja >12 tahun 70 mL/kg.
- Persentase EBV 10%, 15%, 20%.
- MABL sederhana bila Hb awal dan target diisi.

## Build APK tanpa komputer
1. Buat repository GitHub baru bernama `PediaAnesth-Calculator`.
2. Unggah seluruh isi folder project ini ke repository (bukan folder ZIP-nya).
3. Buka tab **Actions**, pilih **Build Android APK**, lalu tekan **Run workflow**.
4. Setelah selesai, buka hasil workflow dan unduh artifact `PediaAnesthCalculator-debug`.
5. Ekstrak ZIP artifact, lalu instal `app-debug.apk` di Android. Jika diminta, izinkan instalasi dari sumber tersebut.

## Catatan klinis penting
Estimasi berat berdasarkan usia hanya pendekatan saat berat aktual tidak tersedia. Jangan gunakan estimasi ini sebagai satu-satunya dasar dosis obat, transfusi, atau keputusan klinis. Untuk usia 13–16 tahun, masukkan berat aktual. EBV dan MABL adalah estimasi; interpretasi wajib mengikuti kondisi pasien, hasil laboratorium, dan protokol rumah sakit. MABL yang ditampilkan memakai rumus sederhana dan tidak menggantikan penilaian klinis.

## Referensi rumus berat
- APLS age-based formula: 0–12 bulan `(0.5 × usia bulan) + 4`; 1–5 tahun `(2 × usia tahun) + 8`; 6–12 tahun `(3 × usia tahun) + 7`.
- Luscombe & Owens: `(3 × usia tahun) + 7` untuk kelompok 6–12 tahun dalam implementasi ini.
- Referensi ringkasan formula: https://pubmed.ncbi.nlm.nih.gov/18021105/
- Contoh penerapan formula APLS dan pembatasan kelompok usia: https://www.towardpcc.com/calculators/apls-weight

Aplikasi ini adalah alat bantu hitung, bukan pengganti protokol klinis atau penilaian dokter/perawat anestesi yang bertanggung jawab.
