-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 06 Jul 2025 pada 07.42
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
-- Database: `helpdeskdb`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_sementara`
--

CREATE TABLE `data_sementara` (
  `id_kategori` varchar(30) NOT NULL,
  `kategori` varchar(100) NOT NULL,
  `deskripsi` text DEFAULT NULL,
  `prioritas` varchar(100) NOT NULL,
  `status` enum('Open','Proses','Selesai','Close') DEFAULT 'Open'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `kategori`
--

CREATE TABLE `kategori` (
  `id_kategori` varchar(20) NOT NULL,
  `nama_kategori` enum('Perangkat Keras','Perangkat Lunak','Jaringan') NOT NULL,
  `deskripsi` text DEFAULT NULL,
  `prioritas` enum('Tinggi','Sedang','Rendah') NOT NULL,
  `sla_jam` varchar(20) NOT NULL,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kategori`
--

INSERT INTO `kategori` (`id_kategori`, `nama_kategori`, `deskripsi`, `prioritas`, `sla_jam`, `created_at`) VALUES
('KTM2506001', 'Perangkat Lunak', 'Printer Rusak', 'Sedang', '1 Jam', '2025-06-21 23:24:03'),
('KTM2506002', 'Perangkat Keras', 'Mouse tidak aktif', 'Rendah', '2 jam', '2025-06-21 23:41:30'),
('KTM2506003', 'Jaringan', 'Jaringan Eror ', 'Tinggi', '3 jam', '2025-06-21 23:42:02'),
('KTM2506004', 'Perangkat Lunak', 'Update windows', 'Rendah', '1 jam', '2025-06-21 23:42:44'),
('KTM2506005', 'Perangkat Lunak', 'Update sofware', 'Sedang', '2 jam', '2025-06-22 14:24:27'),
('KTM2506006', 'Perangkat Lunak', 'Sofware', 'Sedang', '2jam', '2025-06-25 13:18:52'),
('KTM2506007', 'Jaringan', 'Wifi Mati', 'Rendah', '1 jam', '2025-06-25 14:57:33'),
('KTM2506008', 'Perangkat Lunak', 'keyboard mati', 'Rendah', '1 jam', '2025-06-25 14:58:21'),
('KTM2506009', 'Perangkat Lunak', 'Kabel eror', 'Sedang', '2 jam', '2025-06-25 14:59:56'),
('KTM2506010', 'Perangkat Keras', 'Printer rusak', 'Sedang', '3 jam', '2025-06-25 15:00:27');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pegawaii`
--

CREATE TABLE `pegawaii` (
  `id_pegawai` varchar(10) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `jenis_kelamin` enum('Laki-Laki','Perempuan') NOT NULL,
  `jabatan` enum('Admin','User','IT Support','IT Manager','Supervisor') NOT NULL,
  `telepon` varchar(20) DEFAULT NULL,
  `tanggal_bergabung` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pegawaii`
--

INSERT INTO `pegawaii` (`id_pegawai`, `nama`, `email`, `jenis_kelamin`, `jabatan`, `telepon`, `tanggal_bergabung`) VALUES
('PGI2506001', 'Reza', 'reza1@gmail.com', 'Laki-Laki', 'Admin', '081111', '2025-06-12'),
('PGI2506002', 'Doni', 'Doni1@gmail.com', 'Laki-Laki', 'User', '08111111', '2025-06-04'),
('PGI2506003', 'Rani', 'rani123@gmail.com', 'Perempuan', 'User', '098222222', '2025-06-11'),
('PGI2506004', 'Dodir', 'dodi21@gmail.com', 'Laki-Laki', 'User', '081111111', '2025-06-06'),
('PGI2506005', 'Nina', 'nina2@gmail.com', 'Perempuan', 'User', '08222222222', '2025-06-20'),
('PGI2506006', 'Niap', 'nia13@gmail.com', 'Perempuan', 'User', '082222333344', '2025-06-07'),
('PGI2506007', 'Nisa', 'nisa45@gmail.com', 'Perempuan', 'Admin', '081234545', '2025-06-18'),
('PGI2506008', 'Rini', 'rini@gmail.com', 'Perempuan', 'User', '081223344', '2025-06-14'),
('PGI2506009', 'Riski', 'riski21@gmail.com', 'Laki-Laki', 'Admin', '0822111111', '2025-06-07'),
('PGI2506010', 'Nani', 'nani90@gmail.com', 'Laki-Laki', 'User', '0876655544', '2025-06-13'),
('PGI2506011', 'Eki', 'eki23@gmail.com', 'Laki-Laki', 'User', '081234994', '2025-06-12'),
('PGI2506012', 'Beng', 'beng2@gmail.com', 'Laki-Laki', 'User', '082222222222', '2025-06-05'),
('PGI2506015', 'Dodi', 'dodi@gmail,com', 'Laki-Laki', 'User', '0811233333', '2025-06-05'),
('PGI2506018', 'Dida', 'dida@gmail.com', 'Laki-Laki', 'User', '0812334434', '2025-06-13'),
('PGI2506019', 'Roni', 'roni4@gmail.com', 'Laki-Laki', 'User', '081232344', '2025-06-14'),
('PGI2506020', 'Kiki', 'kiki21@gmail.com', 'Laki-Laki', 'Admin', '0812233443', '2025-06-12'),
('PGI2506021', 'Surya', 'Surya23@gmail.com', 'Laki-Laki', 'User', '08755443321212', '2025-06-11'),
('PGI2506022', 'Agus', 'agus21@gmail.com', 'Laki-Laki', 'IT Support', '081283665327', '2025-06-12'),
('PGI2506023', 'Bowo', 'bowo34@gmail.com', 'Laki-Laki', 'User', '0812345433', '2025-06-13'),
('PGI2506024', 'Egi', 'egi12@gmail.com', 'Laki-Laki', 'User', '081111223333', '2025-06-12'),
('PGI2506025', 'Indri', 'indri21@gmail.com', 'Perempuan', 'User', '08122308283', '2025-06-11'),
('PGI2506026', 'Yoga', 'yoga123@gmail.com', 'Laki-Laki', 'User', '081231233422', '2025-06-13'),
('PGI2506027', 'Egi', 'egi98@gmail.com', 'Laki-Laki', 'User', '081233735466327', '2025-06-12'),
('PGI2506028', 'Yogi', 'yogi23@gmail.com', 'Laki-Laki', 'User', '086112334', '2025-06-11');

-- --------------------------------------------------------

--
-- Struktur dari tabel `peminjaman`
--

CREATE TABLE `peminjaman` (
  `id_peminjaman` varchar(30) NOT NULL,
  `tanggal_peminjaman` date NOT NULL,
  `status` enum('Tersedia','Dipinjam','Rusak','Hilang') NOT NULL,
  `id_pegawai` varchar(30) NOT NULL,
  `nama_pegawai` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `peminjaman`
--

INSERT INTO `peminjaman` (`id_peminjaman`, `tanggal_peminjaman`, `status`, `id_pegawai`, `nama_pegawai`) VALUES
('PJN2507001', '2025-07-17', 'Dipinjam', 'PGI2506002', 'Doni'),
('PJN2507002', '2025-07-23', 'Tersedia', 'PGI2506005', 'Nina'),
('PJN2507003', '2025-07-22', 'Dipinjam', 'PGI2506008', 'Rini'),
('PJN2507004', '2025-07-15', 'Dipinjam', 'PGI2506003', 'Rani'),
('PJN2507005', '2025-07-22', 'Dipinjam', 'PGI2506005', 'Nina');

-- --------------------------------------------------------

--
-- Struktur dari tabel `peminjaman_sementara`
--

CREATE TABLE `peminjaman_sementara` (
  `id_perangkat` varchar(20) NOT NULL,
  `jenis_perangkat` varchar(50) NOT NULL,
  `merek` varchar(50) NOT NULL,
  `model` varchar(50) DEFAULT NULL,
  `serial_number` varchar(100) DEFAULT NULL,
  `status` enum('Tersedia','Dipinjam','Rusak','Hilang') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `pengembalian`
--

CREATE TABLE `pengembalian` (
  `id_pengembalian` varchar(30) NOT NULL,
  `id_peminjaman` varchar(30) DEFAULT NULL,
  `tanggal_peminjaman` date DEFAULT NULL,
  `tanggal_pengembalian` date DEFAULT NULL,
  `status` enum('Lengkap','Rusak','Hilang') DEFAULT 'Lengkap',
  `id_pegawai` varchar(30) DEFAULT NULL,
  `nama_pegawai` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pengembalian`
--

INSERT INTO `pengembalian` (`id_pengembalian`, `id_peminjaman`, `tanggal_peminjaman`, `tanggal_pengembalian`, `status`, `id_pegawai`, `nama_pegawai`) VALUES
('PGN2507001', 'PJN2507002', '2025-07-23', '2025-07-30', 'Lengkap', 'PGI2506005', 'Nina'),
('PGN2507002', 'PJN2507003', '2025-07-22', '2025-07-18', 'Lengkap', 'PGI2506008', 'Rini');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pengembalian_sementara`
--

CREATE TABLE `pengembalian_sementara` (
  `id_perangkat` varchar(10) NOT NULL,
  `jenis_perangkat` varchar(100) DEFAULT NULL,
  `merek` varchar(100) DEFAULT NULL,
  `model` varchar(100) DEFAULT NULL,
  `serial_number` varchar(100) DEFAULT NULL,
  `kondisi_perangkat` varchar(100) DEFAULT NULL,
  `keterangan` text DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `perangkat_it`
--

CREATE TABLE `perangkat_it` (
  `id_perangkat` varchar(10) NOT NULL,
  `nama_perangkat` varchar(100) NOT NULL,
  `jenis_perangkat` enum('Laptop','Printer','Switch','Monitor','Lainnya') NOT NULL,
  `merek` varchar(100) DEFAULT NULL,
  `model` varchar(100) DEFAULT NULL,
  `serial_number` varchar(100) DEFAULT NULL,
  `tanggal_pembelian` date DEFAULT NULL,
  `kondisi` enum('Baru','Bekas','Rusak') DEFAULT 'Baru',
  `status` enum('Tersedia','Dipinjam','Rusak') DEFAULT 'Tersedia'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `perangkat_it`
--

INSERT INTO `perangkat_it` (`id_perangkat`, `nama_perangkat`, `jenis_perangkat`, `merek`, `model`, `serial_number`, `tanggal_pembelian`, `kondisi`, `status`) VALUES
('PKT2506001', 'Laptop Kantor 01', 'Laptop', 'Asus', 'ASUS ZenBook 14 UX425', 'L8N0CV01234567', '2025-06-24', 'Baru', 'Tersedia'),
('PKT2506002', 'Switch Lantai 2', 'Switch', 'Cisco', 'Catalyst 2960X-24TS-L', 'SN: FOC1234A0BC', '2025-06-30', 'Bekas', 'Dipinjam'),
('PKT2506003', 'Finance-Monitor-02', 'Monitor', 'Samsung', 'G 24MK600M (24” FHD IPS)', 'SN: H3LMQS123456', '2025-06-24', 'Rusak', 'Rusak');

-- --------------------------------------------------------

--
-- Struktur dari tabel `tiket`
--

CREATE TABLE `tiket` (
  `id_tiket` varchar(30) NOT NULL,
  `start_date` date DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `status` enum('Open','Proses','Selesai','Close') DEFAULT 'Open',
  `id_pegawai` varchar(10) DEFAULT NULL,
  `nama_pegawai` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tiket`
--

INSERT INTO `tiket` (`id_tiket`, `start_date`, `end_date`, `status`, `id_pegawai`, `nama_pegawai`) VALUES
('', '2025-06-12', '2025-06-18', 'Proses', '', ''),
('TKT2506001', '2025-06-12', '2025-06-18', 'Proses', 'PGI2506007', 'Nisa'),
('TKT2506002', '2025-06-10', '2025-06-26', 'Selesai', 'PGI2506007', 'Nisa'),
('TKT2506003', '2025-06-20', '2025-06-28', 'Proses', 'PGI2506008', 'Rini'),
('TKT2506004', '2025-06-17', '2025-06-19', 'Open', 'PGI2506006', 'Niap'),
('TKT2507001', '2025-07-16', '2025-07-17', 'Open', 'PGI2506005', 'Nina'),
('TKT2507002', '2025-07-17', '2025-07-19', 'Proses', 'PGI2506005', 'Nina');

-- --------------------------------------------------------

--
-- Struktur dari tabel `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `role` enum('admin','user') NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `users`
--

INSERT INTO `users` (`user_id`, `username`, `password`, `role`, `full_name`, `email`, `created_at`) VALUES
(3, 'Ahmad', 'ahmad123', 'admin', 'Ahmad Nurdin', 'ahmad@gmail.com', '2025-05-28 14:38:45'),
(4, 'yantonih', 'yanto123', 'admin', 'yanto ria', 'yanto@gmail.com', '2025-05-28 14:39:16'),
(12, 'redo', 'redo123', 'admin', 'redo hardianto', 'redo@mail.com', '2025-05-28 14:39:50'),
(13, 'hariyono', 'hari123', 'admin', 'yono', 'yono@mail.com', '2025-06-13 18:28:58');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `data_sementara`
--
ALTER TABLE `data_sementara`
  ADD PRIMARY KEY (`id_kategori`);

--
-- Indeks untuk tabel `kategori`
--
ALTER TABLE `kategori`
  ADD PRIMARY KEY (`id_kategori`);

--
-- Indeks untuk tabel `pegawaii`
--
ALTER TABLE `pegawaii`
  ADD PRIMARY KEY (`id_pegawai`);

--
-- Indeks untuk tabel `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`id_peminjaman`);

--
-- Indeks untuk tabel `peminjaman_sementara`
--
ALTER TABLE `peminjaman_sementara`
  ADD PRIMARY KEY (`id_perangkat`),
  ADD UNIQUE KEY `serial_number` (`serial_number`);

--
-- Indeks untuk tabel `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD PRIMARY KEY (`id_pengembalian`),
  ADD KEY `id_peminjaman` (`id_peminjaman`),
  ADD KEY `id_pegawai` (`id_pegawai`);

--
-- Indeks untuk tabel `pengembalian_sementara`
--
ALTER TABLE `pengembalian_sementara`
  ADD PRIMARY KEY (`id_perangkat`);

--
-- Indeks untuk tabel `perangkat_it`
--
ALTER TABLE `perangkat_it`
  ADD PRIMARY KEY (`id_perangkat`);

--
-- Indeks untuk tabel `tiket`
--
ALTER TABLE `tiket`
  ADD PRIMARY KEY (`id_tiket`);

--
-- Indeks untuk tabel `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD CONSTRAINT `pengembalian_ibfk_1` FOREIGN KEY (`id_peminjaman`) REFERENCES `peminjaman` (`id_peminjaman`),
  ADD CONSTRAINT `pengembalian_ibfk_2` FOREIGN KEY (`id_pegawai`) REFERENCES `pegawaii` (`id_pegawai`);

--
-- Ketidakleluasaan untuk tabel `pengembalian_sementara`
--
ALTER TABLE `pengembalian_sementara`
  ADD CONSTRAINT `pengembalian_sementara_ibfk_1` FOREIGN KEY (`id_perangkat`) REFERENCES `perangkat_it` (`id_perangkat`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
