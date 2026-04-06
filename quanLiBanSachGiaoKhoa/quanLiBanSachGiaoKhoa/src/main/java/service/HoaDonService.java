/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import entity.HoaDon;
import util.DBConnect;
import java.io.FileOutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class HoaDonService {
    
    
    public int create(HoaDon hd){
        String sql = "insert into HoaDon(maNV,maKH,maPGG,trangThai) values(?,?,?,?)";
        try (Connection con = DBConnect.getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, hd.getMaNV());
                    ps.setInt(2, hd.getMaKH());
            if (hd.getMaPGG() != null) {
                ps.setInt(3, hd.getMaPGG());
            } else { 
                ps.setNull(3, java.sql.Types.INTEGER);
            } 
            ps.setInt(4, 0);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) { 
            e.printStackTrace();
        } 
        return -1; 
    }
    

    // Lấy danh sách hóa đơn để hiển thị trên table master
    public List<HoaDon> getDanhSachHoaDon() {
        List<HoaDon> list = new ArrayList<>();

        String sql = "SELECT hd.maHD, hd.ngayLap, kh.tenKH, hd.trangThai, " +
                 "SUM(ct.soLuong * ct.donGia - ct.giamGia) AS tongTien " +
                 "FROM HoaDon hd " +
                 "JOIN KhachHang kh ON hd.maKH = kh.maKH " +
                 "LEFT JOIN HoaDonChiTiet ct ON hd.maHD = ct.maHD " +
                  "WHERE hd.trangThai = 1 "+ // chỉ lấy hóa đơn đã thanh toán
                 "GROUP BY hd.maHD, hd.ngayLap, kh.tenKH, hd.trangThai " +
                 "ORDER BY hd.maHD DESC"
                ;

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHD(rs.getInt("maHD"));
                hd.setNgayLap(rs.getDate("ngayLap"));
                hd.setTenKH(rs.getString("tenKH"));
                hd.setTrangThai(rs.getInt("trangThai"));
                hd.setTongTien(rs.getDouble("tongTien"));

                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    public void updateTrangThai(int maHD, int trangThai) {
    String sql = "UPDATE HoaDon SET trangThai = ? WHERE maHD = ?";

    try (Connection con = DBConnect.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, trangThai);
        ps.setInt(2, maHD);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}   
    
    // Lấy danh sách hóa đơn theo tên khách hàng
    public List<HoaDon> searchByTenKH(String tenKH) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT hd.maHD, hd.ngayLap, kh.tenKH, hd.trangThai, " +
                     "SUM(ct.soLuong * ct.donGia - ct.giamGia) AS tongTien " +
                     "FROM HoaDon hd " +
                     "JOIN KhachHang kh ON hd.maKH = kh.maKH " +
                     "LEFT JOIN HoaDonChiTiet ct ON hd.maHD = ct.maHD " +
                     "WHERE hd.trangThai = 1 AND kh.tenKH LIKE ? " + // tìm theo tên
                     "GROUP BY hd.maHD, hd.ngayLap, kh.tenKH, hd.trangThai " +
                     "ORDER BY hd.maHD DESC";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + tenKH + "%"); // LIKE '%tenKH%'
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHD(rs.getInt("maHD"));
                hd.setNgayLap(rs.getDate("ngayLap"));
                hd.setTenKH(rs.getString("tenKH"));
                hd.setTrangThai(rs.getInt("trangThai"));
                hd.setTongTien(rs.getDouble("tongTien"));
                list.add(hd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
//    public static void exportHoaDon(List<HoaDon> list, String path) {
//        try (Workbook workbook = new XSSFWorkbook()) {
//            Sheet sheet = (Sheet) workbook.createSheet("HoaDon");
//
//            // Tạo header
//            Row header = sheet.createRow(0);
//            header.createCell(0).setCellValue("Mã Hóa Đơn");
//            header.createCell(1).setCellValue("Ngày Lập");
//            header.createCell(2).setCellValue("Tên Khách Hàng");
//            header.createCell(3).setCellValue("Trạng Thái");
//            header.createCell(4).setCellValue("Tổng Tiền");
//
//            // Thêm dữ liệu
//            int rowIndex = 1;
//            for (HoaDon hd : list) {
//                Row row = sheet.createRow(rowIndex++);
//                row.createCell(0).setCellValue(hd.getMaHD());
//                row.createCell(1).setCellValue(hd.getNgayLap().toString());
//                row.createCell(2).setCellValue(hd.getTenKH());
//                row.createCell(3).setCellValue(hd.getTrangThai() == 1 ? "Đã thanh toán" : "Chưa thanh toán");
//                row.createCell(4).setCellValue(hd.getTongTien());
//            }
//
//            // Tự động căn chỉnh độ rộng cột
//            for (int i = 0; i < 5; i++) {
//                sheet.autoSizeColumn(i);
//            }
//
//            // Ghi file
//            FileOutputStream fos = new FileOutputStream(path);
//            workbook.write(fos);
//            fos.close();
//
//            System.out.println("Xuất Excel thành công: " + path);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}


