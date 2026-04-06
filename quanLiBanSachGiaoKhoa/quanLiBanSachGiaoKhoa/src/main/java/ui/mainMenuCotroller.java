/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ui;

import javax.swing.JDialog;
import javax.swing.JFrame;
import util.XDialog;

/**
 *
 * @author Admin
 */
interface mainMenuCotroller {

    void init();

    default void exit() {
        if (XDialog.confirm("Bạn muốn kết thúc?")) {
            System.exit(0);
        }
    }

    default void showJDialog(JDialog dialog) {
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

//    default void showWelcomeJDialog(JFrame frame) {
//        this.showJDialog(new WelcomeJDialog(frame, true));
//    }
    default void showChangePasswordJDialog(JFrame frame) {
        this.showJDialog(new ChangePasswordJDialog(frame, true));
    }

    default void showLoginJDialog(JFrame frame) {
        this.showJDialog(new LoginJDialog1(frame, true));
    }

//    default void showSalesJDialog(JFrame frame) {
//        this.showJDialog(new SalesJDialog(frame, true));
//    }
//
//    default void showHistoryJDialog(JFrame frame) {
//        this.showJDialog(new HistoryJDialog(frame, true));
//    }
    default void showQLSach(JFrame frame) {
        this.showJDialog(new QLSach1(frame, true));
    }

    default void showKhachHangJDialog(JFrame frame) {
        this.showJDialog(new KhachHangJDialog(frame, true));
    }

//    default void showCardManagerJDialog(JFrame frame) {
//        this.showJDialog(new CardManagerJDialog(frame, true));
//    }
    default void showTaiKhoanJDialog(JFrame frame) {
        this.showJDialog(new TaiKhoanJDialog(frame, true));
    }

    default void showTacGiaJDialog(JFrame frame) {
        this.showJDialog(new TacGiaJDialog(frame,   true));
    }
    
    default void showHoaDonJDialog(JFrame frame) {
        this.showJDialog(new HoaDonJDialog(frame,   true));
    }
    
    default void showBanHangJDialog(JFrame frame) {
        this.showJDialog(new BanHangJDialog(frame, true));
    }
//
//    default void showUserManagerJDialog(JFrame frame) {
//        this.showJDialog(new UserManagerJDialog(frame, true));
//    }
//
//    default void showRevenueManagerJDialog(JFrame frame) {
//        this.showJDialog(new RevenueJDialog(frame, true));
//    }
}
