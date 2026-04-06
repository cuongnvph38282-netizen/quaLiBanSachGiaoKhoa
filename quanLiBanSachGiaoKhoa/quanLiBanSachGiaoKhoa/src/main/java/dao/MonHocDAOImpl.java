/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.MonHoc;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class MonHocDAOImpl implements MonHocDAO {

    String createSql = "INSERT INTO MonHoc (tenMonHoc) VALUES (?)";

    String updateSql = "UPDATE MonHoc SET tenMonHoc = ? WHERE maMH=?";

    String deleteSql = "DELETE FROM MonHoc WHERE maMH=?";

    String findAllSql = "SELECT * FROM MonHoc";

    String findByIdSql = "SELECT * FROM MonHoc WHERE maMH=?";

    @Override
    public MonHoc create(MonHoc entity) {
        Object[] values = {
            entity.getTenMonHoc(),
            
            
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(MonHoc entity) {
        Object[] values = {
            entity.getTenMonHoc(),
            entity.getMaMH(),
           
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String tenDangNhap) {
        XJdbc.executeUpdate(deleteSql, tenDangNhap);
    }

    @Override
    public List<MonHoc> findAll() {
        return XQuery.getBeanList(MonHoc.class, findAllSql);
    }

    @Override
    public MonHoc findById(String tenDangNhap) {
        return XQuery.getSingleBean(MonHoc.class, findByIdSql, tenDangNhap);

    }

}
