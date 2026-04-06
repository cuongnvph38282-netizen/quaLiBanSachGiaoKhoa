/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Admin
 */
public class BoSach {
    private int maBoSach;
    private String tenBoSach;
    private String maNXB;

    public BoSach(String tenBoSach, String maNXB) {
        this.tenBoSach = tenBoSach;
        this.maNXB = maNXB;
    }

    public int getMaBoSach() {
        return maBoSach;
    }

    public void setMaBoSach(int maBoSach) {
        this.maBoSach = maBoSach;
    }

    public String getTenBoSach() {
        return tenBoSach;
    }

    public void setTenBoSach(String tenBoSach) {
        this.tenBoSach = tenBoSach;
    }

    public String getMaNXB() {
        return maNXB;
    }

    public void setMaNXB(String maNXB) {
        this.maNXB = maNXB;
    }

    public BoSach(int maBoSach, String tenBoSach, String maNXB) {
        this.maBoSach = maBoSach;
        this.tenBoSach = tenBoSach;
        this.maNXB = maNXB;
    }

    public BoSach() {
    }

    
}
