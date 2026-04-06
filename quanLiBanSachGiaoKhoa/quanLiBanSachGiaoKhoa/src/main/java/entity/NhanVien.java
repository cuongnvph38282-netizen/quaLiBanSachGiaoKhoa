/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Date;
import java.util.Vector;

/**
 *
 * @author kaminh
 */
public class NhanVien {

    
    private int maNV;
    private String tenNV;
    private String sdt;
    private String email;
    private String chucVu;
    private Date ngayVaoLam;
    private String diaChi;
    private String tenDangNhap;
    private String matKhau;
    private String vaiTro;

    public NhanVien(String tenNV, String sdt, String email, String chucVu, Date ngayVaoLam, String diaChi, String tenDangNhap, String matKhau, String vaiTro) {
        this.tenNV = tenNV;
        this.sdt = sdt;
        this.email = email;
        this.chucVu = chucVu;
        this.ngayVaoLam = ngayVaoLam;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.vaiTro = vaiTro;
    }

    public int getMaNV() {
        return maNV;
    }

    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public Date getNgayVaoLam() {
        return ngayVaoLam;
    }

    public void setNgayVaoLam(Date ngayVaoLam) {
        this.ngayVaoLam = ngayVaoLam;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }

    public NhanVien(int maNV, String tenNV, String sdt, String email, String chucVu, Date ngayVaoLam, String diaChi, String tenDangNhap, String matKhau, String vaiTro) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.sdt = sdt;
        this.email = email;
        this.chucVu = chucVu;
        this.ngayVaoLam = ngayVaoLam;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.vaiTro = vaiTro;
    }

    public NhanVien() {
    }

    
    public static Builder builder() {
    return new Builder();
}

public static class Builder {
    private int maNV;
    private String tenNV;
    private String sdt;
    private String email;
    private String chucVu;
    private Date ngayVaoLam;
    private String diaChi;
    private String tenDangNhap;
    private String matKhau;
    private String vaiTro;

    public Builder maNV(int maNV) {
        this.maNV = maNV;
        return this;
    }

    public Builder tenNV(String tenNV) {
        this.tenNV = tenNV;
        return this;
    }

    public Builder sdt(String sdt) {
        this.sdt = sdt;
        return this;
    }

    public Builder email(String email) {
        this.email = email;
        return this;
    }

    public Builder chucVu(String chucVu) {
        this.chucVu = chucVu;
        return this;
    }

    public Builder ngayVaoLam(Date ngayVaoLam) {
        this.ngayVaoLam = ngayVaoLam;
        return this;
    }

    public Builder diaChi(String diaChi) {
        this.diaChi = diaChi;
        return this;
    }

    public Builder tenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
        return this;
    }

    public Builder matKhau(String matKhau) {
        this.matKhau = matKhau;
        return this;
    }

    public Builder vaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
        return this;
    }

    public NhanVien build() {
        return new NhanVien(maNV, tenNV, sdt, email, chucVu, ngayVaoLam, diaChi, tenDangNhap, matKhau, vaiTro);
    }
}
}
