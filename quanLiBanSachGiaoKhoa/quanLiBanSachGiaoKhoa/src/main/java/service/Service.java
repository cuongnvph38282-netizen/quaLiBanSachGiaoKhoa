/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import entity.NhanVien;
import java.sql.*;
import java.util.ArrayList;
import util.DBConnect;

//cho nhân viên
public class Service {

    public ArrayList<NhanVien> getAll() {
        ArrayList<NhanVien> arl = new ArrayList<>();
        try {
            String sql = "select maNV,tenNV,sdt,email,diaChi,chucVu,ngayVaoLam,tenDangNhap,matKhau,vaiTro from NhanVien";
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int maNV = rs.getInt("maNV");
                String tenNV = rs.getString("tenNV");
                String sdt = rs.getString("sdt");
                String email = rs.getString("email");
                String diaChi = rs.getString("diaChi");
                String chucVu = rs.getString("chucVu");
                Date date = rs.getDate("ngayVaoLam");
                String ngayVaoLam = util.XDate.format(date, "dd/MM/yyyy");
                String tenDangNhap = rs.getString("tenDangNhap");
                String matKhau = rs.getString("matKhau");
                String vaiTro = rs.getString("vaiTro");

                arl.add(new NhanVien(maNV, tenNV, sdt, email, chucVu, date, diaChi, tenDangNhap, matKhau, vaiTro));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arl;
    }

    public int delete(int maNV) {
        try {
            String sql = "delete from NhanVien\n"
                    + "where maNV = ?";
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setObject(1, maNV);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int Them(NhanVien model) {
        String sql = "insert into NhanVien(tenNV,sdt,email,diaChi,chucVu,ngayVaoLam,tenDangNhap,matKhau,vaiTro)"
                + "values(?,?,?,?,?,?,?,?,?)";
        try {
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setObject(1, model.getTenNV());
            ps.setObject(2, model.getSdt());
            ps.setObject(3, model.getEmail());
            ps.setObject(4, model.getDiaChi());
            ps.setObject(5, model.getChucVu());
            ps.setDate(6, new java.sql.Date(model.getNgayVaoLam().getTime()));
            ps.setObject(7, model.getTenDangNhap());
            ps.setObject(8, model.getMatKhau());
            ps.setObject(9, model.getVaiTro());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int Update(NhanVien model) {
        String sql = "update NhanVien\n"
                + "set tenNV = ?, sdt = ?, email = ?, diaChi = ?, chucVu = ?, ngayVaoLam = ?, tenDangNhap = ?, matKhau = ?, vaiTro = ?\n"
                + "where maNV = ?";
        try {
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setObject(1, model.getTenNV());
            ps.setObject(2, model.getSdt());
            ps.setObject(3, model.getEmail());
            ps.setObject(4, model.getDiaChi());
            ps.setObject(5, model.getChucVu());
            ps.setDate(6, new java.sql.Date(model.getNgayVaoLam().getTime()));
            ps.setObject(7, model.getTenDangNhap());
            ps.setObject(8, model.getMatKhau());
            ps.setObject(9, model.getVaiTro());
            ps.setObject(10, model.getMaNV());
            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

}
