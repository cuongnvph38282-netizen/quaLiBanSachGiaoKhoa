/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Admin
 */
public class MonHoc {

    private int maMH;
    private String tenMonHoc;

    public MonHoc(String tenMonHoc) {
        this.tenMonHoc = tenMonHoc;
    }

    public int getMaMH() {
        return maMH;
    }

    public void setMaMH(int maMH) {
        this.maMH = maMH;
    }

    public String getTenMonHoc() {
        return tenMonHoc;
    }

    public void setTenMonHoc(String tenMonHoc) {
        this.tenMonHoc = tenMonHoc;
    }

    public MonHoc(int maMH, String tenMonHoc) {
        this.maMH = maMH;
        this.tenMonHoc = tenMonHoc;
    }

    public MonHoc() {
    }

    

}
