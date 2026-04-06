/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.sql.*;
import entity.HoaDonChiTiet;
import java.util.ArrayList;
import java.util.List;
import util.DBConnect;

/**
 *
 * @author kaminh
 */
public class HoaDonChiTietService {
    public void addOrUpdate(HoaDonChiTiet ct) {
    String checkSql = "SELECT * FROM HoaDonChiTiet WHERE maHD = ? AND maS = ?";

    try (Connection con = DBConnect.getConnection();
         PreparedStatement psCheck = con.prepareStatement(checkSql)) {

        psCheck.setInt(1, ct.getMaHD());
        psCheck.setString(2, ct.getMaS());

        ResultSet rs = psCheck.executeQuery();

        if (rs.next()) {
            // đã có → update
            String updateSql = "UPDATE HoaDonChiTiet SET soLuong = soLuong + ? WHERE maHD = ? AND maS = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateSql);

            psUpdate.setInt(1, ct.getSoLuong());
            psUpdate.setInt(2, ct.getMaHD());
            psUpdate.setString(3, ct.getMaS());

            psUpdate.executeUpdate();

        } else {
            // chưa có → insert
            String insertSql = "INSERT INTO HoaDonChiTiet(maHD, maS, soLuong, donGia, giamGia) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertSql);

            psInsert.setInt(1, ct.getMaHD());
            psInsert.setString(2, ct.getMaS());
            psInsert.setInt(3, ct.getSoLuong());
            psInsert.setBigDecimal(4, java.math.BigDecimal.valueOf(ct.getDonGia()));
            psInsert.setBigDecimal(5, java.math.BigDecimal.valueOf(ct.getGiamGia()));

            psInsert.executeUpdate();
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void delete(int maHDCT) {
    String sql = "DELETE FROM HoaDonChiTiet WHERE maHDCT = ?";

    try (Connection con = DBConnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, maHDCT);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    


    // Lấy danh sách chi tiết hóa đơn theo maHD
    public List<HoaDonChiTiet> getChiTietByHoaDonId(int maHD) {
        List<HoaDonChiTiet> list = new ArrayList<>();

        String sql = "SELECT ct.maS, sp.tenTieuDe, ct.soLuong, ct.donGia, ct.giamGia, " +
                     "(ct.soLuong * ct.donGia - ct.giamGia) AS thanhTien " +
                     "FROM HoaDonChiTiet ct " +
                     "JOIN Sach sp ON ct.maS = sp.maS " +
                     "WHERE ct.maHD = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maHD);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDonChiTiet hdct = new HoaDonChiTiet();
                    hdct.setMaS(rs.getString("maS"));
                    hdct.setTenTieuDe(rs.getString("tenTieuDe"));
                    hdct.setSoLuong(rs.getInt("soLuong"));
                    hdct.setDonGia(rs.getDouble("donGia"));
                    hdct.setGiamGia(rs.getDouble("giamGia"));
                    hdct.setThanhTien(rs.getDouble("thanhTien"));

                    list.add(hdct);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


}
