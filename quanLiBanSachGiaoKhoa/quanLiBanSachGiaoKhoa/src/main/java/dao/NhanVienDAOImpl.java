/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.NhanVien;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class NhanVienDAOImpl implements NhanVienDAO {

    String createSql = "INSERT INTO NhanVien (maNV, tenNV, sdt, email, chucVu, ngayVaoLam, diaChi, tenDangNhap, matKhau, vaiTro) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    String updateSql = "UPDATE NhanVien SET tenNV=?, sdt=?, email=?, chucVu=?, ngayVaoLam=?, diaChi=?, matKhau=?, vaiTro=? WHERE tenDangNhap=?";

    String deleteSql = "DELETE FROM NhanVien WHERE tenDangNhap=?";

    String findAllSql = "SELECT * FROM NhanVien";

    String findByIdSql = "SELECT * FROM NhanVien WHERE tenDangNhap=?";

    @Override
    public NhanVien create(NhanVien entity) {
        Object[] values = {
            entity.getMaNV(),
            entity.getTenNV(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getChucVu(),
            entity.getNgayVaoLam(),
            entity.getDiaChi(),
            entity.getTenDangNhap(),
            entity.getMatKhau(),
            entity.getVaiTro()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(NhanVien entity) {
        Object[] values = {
            entity.getTenNV(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getChucVu(),
            entity.getNgayVaoLam(),
            entity.getDiaChi(),
            entity.getMatKhau(),
            entity.getVaiTro(),
            entity.getTenDangNhap()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String tenDangNhap) {
        XJdbc.executeUpdate(deleteSql, tenDangNhap);
    }

    @Override
    public List<NhanVien> findAll() {
        return XQuery.getBeanList(NhanVien.class, findAllSql);
    }

    @Override
    public NhanVien findById(String tenDangNhap) {
        return XQuery.getSingleBean(NhanVien.class, findByIdSql, tenDangNhap);

    }

}
