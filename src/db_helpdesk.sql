-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 27 Nov 2025 pada 16.01
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_helpdesk`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `akun`
--

CREATE TABLE `akun` (
  `id_user` varchar(30) NOT NULL,
  `username` varchar(30) NOT NULL,
  `password` varchar(50) NOT NULL,
  `nama` varchar(30) NOT NULL,
  `email` varchar(50) NOT NULL,
  `jenis` enum('Admin','User') NOT NULL DEFAULT 'User',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `akun`
--

INSERT INTO `akun` (`id_user`, `username`, `password`, `nama`, `email`, `jenis`, `created_at`, `updated_at`) VALUES
('PGA2511001', 'adi', 'e10adc3949ba59abbe56e057f20f883e', 'adi', 'adi21@gmail.com', 'Admin', '2025-11-23 17:34:23', '2025-11-26 17:02:46'),
('PGA2511002', 'iwan', 'e10adc3949ba59abbe56e057f20f883e', 'iwan', 'iwan21@gmail.com', 'Admin', '2025-11-23 17:38:03', '2025-11-23 17:38:03'),
('PGA2511003', 'deni', 'e10adc3949ba59abbe56e057f20f883e', 'Deni', 'deni23@gmail.com', 'User', '2025-11-25 14:50:44', '2025-11-25 14:50:44'),
('PGA2511004', 'bayu', 'e10adc3949ba59abbe56e057f20f883e', 'bayu', 'bayu123@gmail.com', 'User', '2025-11-25 14:50:54', '2025-11-25 14:50:54'),
('PGA2511005', 'ijal', 'e10adc3949ba59abbe56e057f20f883e', 'ijal', 'ijal12@gmail.com', 'User', '2025-11-27 14:41:04', '2025-11-27 14:41:04');

-- --------------------------------------------------------

--
-- Struktur dari tabel `detail_peminjaman`
--

CREATE TABLE `detail_peminjaman` (
  `id_detail_peminjaman` int(11) NOT NULL,
  `id_peminjaman` varchar(20) NOT NULL,
  `id_perangkat` varchar(10) NOT NULL,
  `jumlah` int(11) DEFAULT 1,
  `keterangan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `detail_pengembalian`
--

CREATE TABLE `detail_pengembalian` (
  `id_detail_pengembalian` int(11) NOT NULL,
  `id_pengembalian` varchar(20) NOT NULL,
  `id_detail_peminjaman` int(11) NOT NULL,
  `kondisi_perangkat` enum('Baik','Rusak Ringan','Rusak Berat') DEFAULT 'Baik',
  `catatan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `incident`
--

CREATE TABLE `incident` (
  `id_incident` varchar(20) NOT NULL,
  `nama_incident` enum('Perangkat Keras','Perangkat Lunak','Jaringan','Lainnya') NOT NULL,
  `deskripsi` text DEFAULT NULL,
  `prioritas` enum('P1 - Urgent','P2 - High','P3 - Medium','P4 - Low') NOT NULL,
  `status_incident` enum('Open','In Progress','Closed') DEFAULT 'Open',
  `created_at` datetime DEFAULT current_timestamp(),
  `id_user` char(10) DEFAULT NULL,
  `id_pegawai` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `pegawai`
--

CREATE TABLE `pegawai` (
  `id_pegawai` varchar(10) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `jenis_kelamin` enum('Laki-Laki','Perempuan') NOT NULL,
  `jabatan` enum('Admin','User','IT Support','IT Manager') NOT NULL,
  `telepon` varchar(20) DEFAULT NULL,
  `tanggal_bergabung` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pegawai`
--

INSERT INTO `pegawai` (`id_pegawai`, `nama`, `email`, `jenis_kelamin`, `jabatan`, `telepon`, `tanggal_bergabung`) VALUES
('PGI2511001', 'adi', 'adi21@gmail.com', 'Laki-Laki', 'Admin', '08126559559', '2025-11-03'),
('PGI2511002', 'iwan', 'iwan21@gmail.com', 'Laki-Laki', 'Admin', '081364465565', '2025-11-11'),
('PGI2511003', 'Deni', 'deni23@gmail.com', 'Laki-Laki', 'User', '081654566565', '2025-11-12'),
('PGI2511004', 'bayu', 'bayu123@gmail.com', 'Laki-Laki', 'User', '081235464454', '2025-11-14'),
('PGI2511005', 'ijal', 'ijal12@gmail.com', 'Laki-Laki', 'User', '081223399339', '2025-11-03');

-- --------------------------------------------------------

--
-- Struktur dari tabel `peminjaman`
--

CREATE TABLE `peminjaman` (
  `id_peminjaman` varchar(20) NOT NULL,
  `id_user` varchar(10) DEFAULT NULL,
  `id_pegawai` varchar(10) DEFAULT NULL,
  `tanggal_pinjam` datetime DEFAULT current_timestamp(),
  `status_peminjaman` enum('Tersedia','Dipinjam','Dikembalikan','Dibatalkan') DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `pengembalian`
--

CREATE TABLE `pengembalian` (
  `id_pengembalian` varchar(20) NOT NULL,
  `id_peminjaman` varchar(20) NOT NULL,
  `id_user` varchar(10) DEFAULT NULL,
  `id_pegawai` varchar(10) DEFAULT NULL,
  `tanggal_pengembalian` datetime DEFAULT current_timestamp(),
  `status_pengembalian` enum('Dikembalikan','Sebagian','Dibatalkan') DEFAULT 'Dikembalikan',
  `catatan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `perangkat`
--

CREATE TABLE `perangkat` (
  `id_perangkat` varchar(10) NOT NULL,
  `nama_perangkat` varchar(100) NOT NULL,
  `jenis_perangkat` enum('Laptop','Printer','Switch','Monitor','LAN','Router','Server') NOT NULL,
  `merek` varchar(100) DEFAULT NULL,
  `model` varchar(100) DEFAULT NULL,
  `serial_number` varchar(100) DEFAULT NULL,
  `tanggal_pembelian` date DEFAULT NULL,
  `kondisi` enum('Baru','Bekas','Rusak') NOT NULL,
  `status` enum('Tersedia','Dipinjam','Rusak') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `perangkat`
--

INSERT INTO `perangkat` (`id_perangkat`, `nama_perangkat`, `jenis_perangkat`, `merek`, `model`, `serial_number`, `tanggal_pembelian`, `kondisi`, `status`) VALUES
('PKT2511001', 'Laptop Kantor 01', 'Laptop', 'Asus', 'ASUS ZenBook 14 UX425', 'SN10004567', '2025-11-11', 'Baru', 'Tersedia'),
('PKT2511002', 'Laptop Kantor 02', 'Laptop', 'Dell', 'Latitude 7430', 'SN10004568', '2025-11-08', 'Bekas', 'Tersedia'),
('PKT2511003', 'Monitor Ruang Rapat ', 'Monitor', 'LG', '24MP400-B', 'SN10004570', '2025-11-02', 'Rusak', 'Tersedia');

-- --------------------------------------------------------

--
-- Struktur dari tabel `tiket`
--

CREATE TABLE `tiket` (
  `id_tiket` varchar(20) NOT NULL,
  `id_incident` varchar(20) DEFAULT NULL,
  `id_user` char(10) DEFAULT NULL,
  `id_pegawai` varchar(10) DEFAULT NULL,
  `deskripsi` text DEFAULT NULL,
  `prioritas` enum('Tinggi','Sedang','Rendah') NOT NULL,
  `status_tiket` enum('Open','In Progress','Resolved','Closed','Cancelled') DEFAULT 'Open',
  `tanggal_lapor` datetime DEFAULT current_timestamp(),
  `tanggal_selesai` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `akun`
--
ALTER TABLE `akun`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indeks untuk tabel `detail_peminjaman`
--
ALTER TABLE `detail_peminjaman`
  ADD PRIMARY KEY (`id_detail_peminjaman`),
  ADD KEY `fk_detpeminjaman_peminjaman` (`id_peminjaman`),
  ADD KEY `fk_detpeminjaman_perangkat` (`id_perangkat`);

--
-- Indeks untuk tabel `detail_pengembalian`
--
ALTER TABLE `detail_pengembalian`
  ADD PRIMARY KEY (`id_detail_pengembalian`),
  ADD KEY `fk_detpeng_pengembalian` (`id_pengembalian`),
  ADD KEY `fk_detpeng_detpeminjaman` (`id_detail_peminjaman`);

--
-- Indeks untuk tabel `incident`
--
ALTER TABLE `incident`
  ADD PRIMARY KEY (`id_incident`),
  ADD KEY `fk_incident_user` (`id_user`),
  ADD KEY `fk_incident_pegawai` (`id_pegawai`);

--
-- Indeks untuk tabel `pegawai`
--
ALTER TABLE `pegawai`
  ADD PRIMARY KEY (`id_pegawai`);

--
-- Indeks untuk tabel `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`id_peminjaman`);

--
-- Indeks untuk tabel `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD PRIMARY KEY (`id_pengembalian`),
  ADD KEY `fk_pengembalian_peminjaman` (`id_peminjaman`);

--
-- Indeks untuk tabel `perangkat`
--
ALTER TABLE `perangkat`
  ADD PRIMARY KEY (`id_perangkat`);

--
-- Indeks untuk tabel `tiket`
--
ALTER TABLE `tiket`
  ADD PRIMARY KEY (`id_tiket`),
  ADD KEY `fk_tiket_incident` (`id_incident`),
  ADD KEY `fk_tiket_user` (`id_user`),
  ADD KEY `fk_tiket_pegawai` (`id_pegawai`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `detail_peminjaman`
--
ALTER TABLE `detail_peminjaman`
  MODIFY `id_detail_peminjaman` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `detail_pengembalian`
--
ALTER TABLE `detail_pengembalian`
  MODIFY `id_detail_pengembalian` int(11) NOT NULL AUTO_INCREMENT;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `detail_peminjaman`
--
ALTER TABLE `detail_peminjaman`
  ADD CONSTRAINT `fk_detpeminjaman_peminjaman` FOREIGN KEY (`id_peminjaman`) REFERENCES `peminjaman` (`id_peminjaman`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_detpeminjaman_perangkat` FOREIGN KEY (`id_perangkat`) REFERENCES `perangkat` (`id_perangkat`) ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `detail_pengembalian`
--
ALTER TABLE `detail_pengembalian`
  ADD CONSTRAINT `fk_detpeng_detpeminjaman` FOREIGN KEY (`id_detail_peminjaman`) REFERENCES `detail_peminjaman` (`id_detail_peminjaman`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_detpeng_pengembalian` FOREIGN KEY (`id_pengembalian`) REFERENCES `pengembalian` (`id_pengembalian`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `incident`
--
ALTER TABLE `incident`
  ADD CONSTRAINT `fk_incident_pegawai` FOREIGN KEY (`id_pegawai`) REFERENCES `pegawai` (`id_pegawai`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_incident_user` FOREIGN KEY (`id_user`) REFERENCES `pengguna` (`ID_User`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD CONSTRAINT `fk_pengembalian_peminjaman` FOREIGN KEY (`id_peminjaman`) REFERENCES `peminjaman` (`id_peminjaman`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `tiket`
--
ALTER TABLE `tiket`
  ADD CONSTRAINT `fk_tiket_incident` FOREIGN KEY (`id_incident`) REFERENCES `incident` (`id_incident`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_tiket_pegawai` FOREIGN KEY (`id_pegawai`) REFERENCES `pegawai` (`id_pegawai`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_tiket_user` FOREIGN KEY (`id_user`) REFERENCES `pengguna` (`ID_User`) ON DELETE SET NULL ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
