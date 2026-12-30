-- Chạy toàn bộ file trong SSMS. Dừng nếu tên cơ sở dữ liệu đã tồn tại.
USE master;
SET QUOTED_IDENTIFIER ON;
SET NOCOUNT ON;
IF DB_ID(N'QuanLyPhongTro_Nhom12_Demo') IS NOT NULL
    THROW 51000, N'Database Nhóm 12 đã tồn tại. Không thay đổi dữ liệu.', 1;
EXEC(N'CREATE DATABASE [QuanLyPhongTro_Nhom12_Demo]');
CREATE TABLE #KhoiTaoNhom12 (Ma int);
GO
USE [QuanLyPhongTro_Nhom12_Demo];
GO
IF DB_NAME() <> N'QuanLyPhongTro_Nhom12_Demo' OR OBJECT_ID('tempdb..#KhoiTaoNhom12') IS NULL
    THROW 51001, N'Dừng để bảo vệ dữ liệu hiện có.',1;
DROP TABLE #KhoiTaoNhom12;
SET QUOTED_IDENTIFIER ON;
SET ANSI_NULLS ON;
SET ANSI_PADDING ON;
SET ANSI_WARNINGS ON;
SET CONCAT_NULL_YIELDS_NULL ON;
SET ARITHABORT ON;
SET NUMERIC_ROUNDABORT OFF;
SET XACT_ABORT ON;
BEGIN TRANSACTION;
CREATE TABLE dbo.TaiKhoan (
    MaTK int IDENTITY PRIMARY KEY,
    TenDangNhap nvarchar(50) NOT NULL UNIQUE,
    MatKhau nvarchar(128) NOT NULL
);
-- Tài khoản chủ trọ dành riêng cho bản demo của nhóm.
INSERT dbo.TaiKhoan(TenDangNhap,MatKhau) VALUES (N'admin','1');
CREATE TABLE dbo.Phong (
    MaPhong int IDENTITY PRIMARY KEY,
    TenPhong nvarchar(30) NOT NULL UNIQUE CHECK(LEN(LTRIM(TenPhong)) > 0),
    GiaPhong decimal(15,0) NOT NULL CHECK(GiaPhong > 0)
);
CREATE TABLE dbo.NguoiThue (
    MaNguoiThue int IDENTITY PRIMARY KEY,
    HoTen nvarchar(100) NOT NULL CHECK(LEN(LTRIM(HoTen)) > 0),
    CCCD varchar(12) NOT NULL UNIQUE CHECK(LEN(CCCD)=12 AND CCCD NOT LIKE '%[^0-9]%'),
    SDT varchar(15) NOT NULL CHECK(LEN(SDT) BETWEEN 9 AND 15 AND SDT NOT LIKE '%[^0-9]%'),
    DiaChi nvarchar(250) NULL
);
CREATE TABLE dbo.HopDong (
    MaHD int IDENTITY PRIMARY KEY,
    MaPhong int NOT NULL REFERENCES dbo.Phong(MaPhong),
    MaNguoiThue int NOT NULL REFERENCES dbo.NguoiThue(MaNguoiThue),
    NgayBatDau date NOT NULL,
    NgayKetThuc date NULL,
    TienCoc decimal(15,0) NOT NULL DEFAULT 0 CHECK(TienCoc>=0),
    GiaThue decimal(15,0) NOT NULL CHECK(GiaThue>0),
    CHECK(NgayKetThuc IS NULL OR NgayKetThuc>=NgayBatDau)
);
-- Ngày kết thúc là ngày trả phòng thực tế. NULL nghĩa là đang thuê.
CREATE UNIQUE INDEX UX_PhongDangThue ON dbo.HopDong(MaPhong) WHERE NgayKetThuc IS NULL;
CREATE TABLE dbo.ChiSoDienNuoc (
    MaDN int IDENTITY PRIMARY KEY,
    MaHD int NOT NULL REFERENCES dbo.HopDong(MaHD),
    Thang tinyint NOT NULL CHECK(Thang BETWEEN 1 AND 12),
    Nam smallint NOT NULL CHECK(Nam BETWEEN 1900 AND 9999),
    DienCu int NOT NULL CHECK(DienCu>=0),
    DienMoi int NOT NULL,
    NuocCu int NOT NULL CHECK(NuocCu>=0),
    NuocMoi int NOT NULL,
    DonGiaDien decimal(12,0) NOT NULL CHECK(DonGiaDien>=0),
    DonGiaNuoc decimal(12,0) NOT NULL CHECK(DonGiaNuoc>=0),
    CHECK(DienMoi>=DienCu AND NuocMoi>=NuocCu),
    UNIQUE(MaHD,Thang,Nam)
);
CREATE TABLE dbo.HoaDon (
    MaHoaDon int IDENTITY PRIMARY KEY,
    MaHD int NOT NULL,
    Thang tinyint NOT NULL,
    Nam smallint NOT NULL,
    TienPhong decimal(15,0) NOT NULL CHECK(TienPhong>0),
    TienDien decimal(15,0) NOT NULL CHECK(TienDien>=0),
    TienNuoc decimal(15,0) NOT NULL CHECK(TienNuoc>=0),
    TongTien decimal(16,0) NOT NULL,
    NgayThanhToan date NULL,
    CHECK(TongTien=TienPhong+TienDien+TienNuoc),
    UNIQUE(MaHD,Thang,Nam),
    FOREIGN KEY(MaHD,Thang,Nam) REFERENCES dbo.ChiSoDienNuoc(MaHD,Thang,Nam)
);
-- Dữ liệu minh họa, không phải hồ sơ thật.
INSERT dbo.Phong(TenPhong,GiaPhong) VALUES ('P101',2000000),('P102',2200000),('P103',2000000),('P201',2500000),('P202',2500000);
INSERT dbo.NguoiThue(HoTen,CCCD,SDT,DiaChi) VALUES
(N'Nguyễn An','000000000001','0000000001',N'Hà Nội'),
(N'Lê Minh','000000000002','0000000002',N'Hải Phòng'),
(N'Trần Hà','000000000003','0000000003',N'Đà Nẵng');
INSERT dbo.HopDong(MaPhong,MaNguoiThue,NgayBatDau,TienCoc,GiaThue) VALUES
(1,1,'20260901',2000000,2000000),(3,2,'20260905',1000000,2000000),(4,3,'20260908',2500000,2500000);
INSERT dbo.ChiSoDienNuoc(MaHD,Thang,Nam,DienCu,DienMoi,NuocCu,NuocMoi,DonGiaDien,DonGiaNuoc)
VALUES (1,9,2026,100,130,20,24,3500,15000),(2,9,2026,80,120,10,15,3500,15000),(3,9,2026,55,95,12,18,3500,15000);
INSERT dbo.HoaDon(MaHD,Thang,Nam,TienPhong,TienDien,TienNuoc,TongTien,NgayThanhToan)
VALUES (1,9,2026,2000000,105000,60000,2165000,NULL),(2,9,2026,2000000,140000,75000,2215000,'20260930');
COMMIT;
SELECT DB_NAME() AS TenDatabase,
 (SELECT COUNT(*) FROM dbo.TaiKhoan) AS TaiKhoan,
 (SELECT COUNT(*) FROM dbo.Phong) AS Phong,
 (SELECT COUNT(*) FROM dbo.NguoiThue) AS NguoiThue,
 (SELECT COUNT(*) FROM dbo.HopDong) AS HopDong,
 (SELECT COUNT(*) FROM dbo.ChiSoDienNuoc) AS ChiSoDienNuoc,
 (SELECT COUNT(*) FROM dbo.HoaDon) AS HoaDon;
PRINT N'Đã tạo 6 bảng và dữ liệu mẫu cho Nhóm 12.';
GO

