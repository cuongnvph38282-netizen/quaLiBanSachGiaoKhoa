/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author kaminh
 */
public class HoaDonChiTiet {
    private int maHDCT;
    private int maHD;
    private String maS;
    private int soLuong;
    private double donGia;
    private double giamGia;
    
    private String tenTieuDe;
    private Double thanhTien;

    public HoaDonChiTiet(int maHDCT, int maHD, String maS, int soLuong, double donGia, double giamGia, String tenTieuDe, Double thanhTien) {
        this.maHDCT = maHDCT;
        this.maHD = maHD;
        this.maS = maS;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.giamGia = giamGia;
        this.tenTieuDe = tenTieuDe;
        this.thanhTien = thanhTien;
    }

    public HoaDonChiTiet() {
    }

    public HoaDonChiTiet(int maHD, String maS, int soLuong, double donGia, double giamGia, String tenTieuDe, Double thanhTien) {
        this.maHD = maHD;
        this.maS = maS;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.giamGia = giamGia;
        this.tenTieuDe = tenTieuDe;
        this.thanhTien = thanhTien;
    }

    public HoaDonChiTiet(int maHD, String maS, int soLuong, double donGia, double giamGia) {
        this.maHD = maHD;
        this.maS = maS;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    
    

    public int getMaHDCT() {
        return maHDCT;
    }

    public void setMaHDCT(int maHDCT) {
        this.maHDCT = maHDCT;
    }

    public int getMaHD() {
        return maHD;
    }

    public void setMaHD(int maHD) {
        this.maHD = maHD;
    }

    public String getMaS() {
        return maS;
    }

    public void setMaS(String maS) {
        this.maS = maS;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    public String getTenTieuDe() {
        return tenTieuDe;
    }

    public void setTenTieuDe(String tenTieuDe) {
        this.tenTieuDe = tenTieuDe;
    }

    public Double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(Double thanhTien) {
        this.thanhTien = thanhTien;
    }

   
    
    
}
