-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 23 Jun 2025 pada 14.56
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
  `id_kategori` varchar(20) NOT NULL,
  `kategori` varchar(30) DEFAULT NULL,
  `deskripsi` varchar(100) DEFAULT NULL,
  `prioritas` varchar(30) DEFAULT NULL,
  `status` enum('Open','Proses','Selesai','Close') DEFAULT NULL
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
('KTM2506005', 'Perangkat Lunak', 'Update sofware', 'Sedang', '2 jam', '2025-06-22 14:24:27');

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
('PGI2506004', 'Dodi', 'dodi21@gmail.com', 'Laki-Laki', 'User', '081111111', '2025-06-06'),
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
-- Struktur dari tabel `perangkat`
--

CREATE TABLE `perangkat` (
  `device_id` int(11) NOT NULL,
  `nama_perangkat` varchar(100) NOT NULL,
  `device_type` varchar(50) DEFAULT NULL,
  `serial_number` varchar(50) DEFAULT NULL,
  `merk` varchar(100) NOT NULL,
  `model` varchar(100) NOT NULL,
  `tgl_pembelian` date DEFAULT NULL,
  `status` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `perangkat`
--

INSERT INTO `perangkat` (`device_id`, `nama_perangkat`, `device_type`, `serial_number`, `merk`, `model`, `tgl_pembelian`, `status`) VALUES
(1, 'Laptop', 'Hardware', 'SN-137129391', 'Dell', 'razer 1312', '2025-05-01', 'dibeli'),
(2, 'fsdfodsih', 'fdsfosj', 'fodsfpods', 'sfjdsjfps', 'dfsjspf', '2025-05-21', 'ojsofjosj'),
(3, 'Switch', 'Network', 'SN-12391739', 'TP-LINK', 'TL-300', '2025-05-12', 'Pinjem wa '),
(4, 'Pc ', 'Hardware', '12234566', 'SAMSUNG', 'laptop', '2025-06-12', 'bagus');

-- --------------------------------------------------------

--
-- Struktur dari tabel `tiket`
--

CREATE TABLE `tiket` (
  `id_tiket` varchar(10) NOT NULL,
  `kategori` varchar(100) DEFAULT NULL,
  `deskripsi` text DEFAULT NULL,
  `status` enum('Open','Proses','Selesai','Close') DEFAULT 'Open',
  `nama_pegawai` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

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
-- Indeks untuk tabel `perangkat`
--
ALTER TABLE `perangkat`
  ADD PRIMARY KEY (`device_id`);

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
-- AUTO_INCREMENT untuk tabel `perangkat`
--
ALTER TABLE `perangkat`
  MODIFY `device_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT untuk tabel `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
