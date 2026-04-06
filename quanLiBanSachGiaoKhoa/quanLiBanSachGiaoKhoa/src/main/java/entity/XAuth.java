/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Date;

/**
 *
 * @author Admin
 */
public class XAuth {
     public static NhanVien nhanVien = NhanVien.builder()
            .tenDangNhap("user1")
            .matKhau("123213")
            .vaiTro("Admin")
            .tenNV("User Test")
            .sdt("")
            .email("")
            .chucVu("")
            .ngayVaoLam(new Date())
            .diaChi("")
            .build();
}
