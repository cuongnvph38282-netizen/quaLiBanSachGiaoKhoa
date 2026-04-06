/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.TacGia;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */

public class TacGiaDAOImpl implements TacGiaDAO {

    String createSql = "INSERT INTO TacGia(tenTacGia, ngaySinh, diaChi) VALUES(  ?, ?, ?)";
    String updateSql = "UPDATE TacGia SET  tenTacGia=?, ngaySinh=?, diaChi=? WHERE maTG=?";
    String deleteSql = "DELETE FROM TacGia WHERE maTG=?";
    String findAllSql = "SELECT * FROM TacGia";
    String findByIdSql = "SELECT * FROM TacGia WHERE maTG=?";

    @Override
    public TacGia create(TacGia entity) {
        Object[] values = {
            entity.getTenTacGia(),
            entity.getNgaySinh(),
            entity.getDiaChi()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(TacGia entity) {
        Object[] values = {
            entity.getTenTacGia(),
            entity.getNgaySinh(),
            entity.getDiaChi(),
            entity.getMaTG()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String maTG) {
        XJdbc.executeUpdate(deleteSql, maTG);
    }

    @Override
    public List<TacGia> findAll() {
        return XQuery.getBeanList(TacGia.class, findAllSql);
    }

    @Override
    public TacGia findById(String maTG) {
        return XQuery.getSingleBean(TacGia.class, findByIdSql, maTG);

    }

}
