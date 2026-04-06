/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.Lop;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class BoSachDAOImpl implements LopDAO {

    String createSql = "INSERT INTO Lop (tenLop) VALUES (?)";

    String updateSql = "UPDATE Lop SET tenLop = ? WHERE maLop=?";

    String deleteSql = "DELETE FROM Lop WHERE maLop=?";

    String findAllSql = "SELECT * FROM Lop";

    String findByIdSql = "SELECT * FROM Lop WHERE maLop=?";

    @Override
    public Lop create(Lop entity) {
        Object[] values = {
            entity.getTenLop(),
            
            
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Lop entity) {
        Object[] values = {
            entity.getTenLop(),
            entity.getMaLop(),
           
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String tenDangNhap) {
        XJdbc.executeUpdate(deleteSql, tenDangNhap);
    }

    @Override
    public List<Lop> findAll() {
        return XQuery.getBeanList(Lop.class, findAllSql);
    }

    @Override
    public Lop findById(String tenDangNhap) {
        return XQuery.getSingleBean(Lop.class, findByIdSql, tenDangNhap);

    }

}
