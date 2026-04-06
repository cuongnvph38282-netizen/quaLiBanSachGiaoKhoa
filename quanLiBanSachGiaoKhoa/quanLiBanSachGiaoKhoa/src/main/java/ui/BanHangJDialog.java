package ui;

import entity.HoaDon;
import entity.HoaDonChiTiet;
import entity.KhachHang;
import entity.Sach;
import entity.XAuth;

import service.HoaDonChiTietService;
import service.HoaDonService;
import service.KhachHangDAO;
import service.SachService;

import util.XDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BanHangJDialog extends javax.swing.JDialog {

    private final SachService sachService = new SachService();
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();
    private final HoaDonService hoaDonService = new HoaDonService();
    private final HoaDonChiTietService hoaDonChiTietService = new HoaDonChiTietService();

    private List<KhachHang> danhSachKH;
    private final List<CartItem> gioHang = new ArrayList<>();
    private final DecimalFormat moneyFormat = new DecimalFormat("#,##0");

    private int currentMaHD = -1;
    private boolean hoaDonDaTao = false;

    private JLabel lblMaHD;
    private JLabel lblTrangThaiHD;
    private JButton btnTaoHoaDon;
    private JButton btnHuyHoaDon;

    private JTextField txtTimSach;
    private JButton btnTimSach;
    private JTable tblSach;
    private DefaultTableModel modelSach;
    private JTable tblGioHang;
    private DefaultTableModel modelGioHang;
    private JButton btnXoaSP;
    private JButton btnSuaSoLuong;

    private JComboBox<String> cboKhachHang;
    private JButton btnThemNhanhKH;
    private JLabel lblTenKH;
    private JLabel lblSDT;
    private JLabel lblDiaChi;

    private JLabel lblTongTien;
    private JLabel lblGiamGia;
    private JLabel lblPhaiTra;
    private JTextField txtTienKhachDua;
    private JLabel lblTienThua;

    private JButton btnThanhToan;
    private JButton btnLamMoi;
    private JButton btnDong;

    static class CartItem {
        String maS;
        String tenSach;
        int soLuong;
        double donGia;
        double giamGia;
        int tonKho;

        CartItem(String maS, String tenSach, int soLuong, double donGia, double giamGia, int tonKho) {
            this.maS = maS;
            this.tenSach = tenSach;
            this.soLuong = soLuong;
            this.donGia = donGia;
            this.giamGia = giamGia;
            this.tonKho = tonKho;
        }

        double thanhTien() {
            return soLuong * donGia - giamGia;
        }
    }

    public BanHangJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        setTitle("BÁN HÀNG - POS");
        setSize(1150, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        buildUI();
        loadKhachHang();
        loadAllSach();
        updateUIState();
    }

    private void buildUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(245, 245, 250));

        JLabel lblTitle = new JLabel("BÁN HÀNG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(25, 25, 112));
        lblTitle.setBorder(new EmptyBorder(5, 0, 10, 0));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(640);
        splitPane.setResizeWeight(0.6);
        splitPane.setBorder(null);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setOpaque(false);

        JPanel pnlTimSach = createTitledPanel("TÌM KIẾM SÁCH");
        pnlTimSach.setLayout(new BorderLayout(5, 5));

        JPanel pnlSearchBar = new JPanel(new BorderLayout(5, 0));
        pnlSearchBar.setOpaque(false);
        txtTimSach = new JTextField();
        txtTimSach.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtTimSach.setToolTipText("Nhập tên sách để tìm kiếm...");
        btnTimSach = createStyledButton("Tìm", new Color(41, 128, 185));
        pnlSearchBar.add(txtTimSach, BorderLayout.CENTER);
        pnlSearchBar.add(btnTimSach, BorderLayout.EAST);

        modelSach = new DefaultTableModel(
                new Object[][] {},
                new String[] { "Mã sách", "Tên sách", "Giá", "Tồn kho" }) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblSach = new JTable(modelSach);
        tblSach.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblSach.setRowHeight(25);
        tblSach.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblSach.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollSach = new JScrollPane(tblSach);
        scrollSach.setPreferredSize(new Dimension(600, 180));

        pnlTimSach.add(pnlSearchBar, BorderLayout.NORTH);
        pnlTimSach.add(scrollSach, BorderLayout.CENTER);

        JPanel pnlGioHang = createTitledPanel("GIỎ HÀNG (CHI TIẾT HÓA ĐƠN)");
        pnlGioHang.setLayout(new BorderLayout(5, 5));

        modelGioHang = new DefaultTableModel(
                new Object[][] {},
                new String[] { "Mã sách", "Tên sách", "SL", "Đơn giá", "Giảm giá", "Thành tiền" }) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblGioHang = new JTable(modelGioHang);
        tblGioHang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblGioHang.setRowHeight(25);
        tblGioHang.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblGioHang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollGioHang = new JScrollPane(tblGioHang);

        JPanel pnlGioHangActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 3));
        pnlGioHangActions.setOpaque(false);
        btnXoaSP = createStyledButton("Xóa SP", new Color(192, 57, 43));
        btnSuaSoLuong = createStyledButton("Sửa SL", new Color(243, 156, 18));
        JButton btnGiamGia = createStyledButton("Giảm giá", new Color(142, 68, 173));
        pnlGioHangActions.add(btnXoaSP);
        pnlGioHangActions.add(btnSuaSoLuong);
        pnlGioHangActions.add(btnGiamGia);

        pnlGioHang.add(scrollGioHang, BorderLayout.CENTER);
        pnlGioHang.add(pnlGioHangActions, BorderLayout.SOUTH);

        leftPanel.add(pnlTimSach, BorderLayout.NORTH);
        leftPanel.add(pnlGioHang, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);

        JPanel pnlHoaDon = createTitledPanel("HÓA ĐƠN");
        pnlHoaDon.setLayout(new GridBagLayout());
        GridBagConstraints gbcHD = new GridBagConstraints();
        gbcHD.insets = new Insets(4, 5, 4, 5);
        gbcHD.fill = GridBagConstraints.HORIZONTAL;
        gbcHD.anchor = GridBagConstraints.WEST;

        lblMaHD = new JLabel("Chưa tạo");
        lblMaHD.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblMaHD.setForeground(new Color(192, 57, 43));

        lblTrangThaiHD = new JLabel("⬤ Chưa có hóa đơn");
        lblTrangThaiHD.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblTrangThaiHD.setForeground(new Color(149, 165, 166));

        btnTaoHoaDon = createStyledButton("Tạo hóa đơn", new Color(41, 128, 185));
        btnTaoHoaDon.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnTaoHoaDon.setPreferredSize(new Dimension(140, 36));

        btnHuyHoaDon = createStyledButton("Hủy HĐ", new Color(192, 57, 43));
        btnHuyHoaDon.setPreferredSize(new Dimension(90, 36));

        gbcHD.gridx = 0;
        gbcHD.gridy = 0;
        gbcHD.weightx = 0.3;
        pnlHoaDon.add(createLabel("Mã HĐ:"), gbcHD);
        gbcHD.gridx = 1;
        gbcHD.weightx = 0.7;
        pnlHoaDon.add(lblMaHD, gbcHD);

        gbcHD.gridx = 0;
        gbcHD.gridy = 1;
        gbcHD.weightx = 0.3;
        pnlHoaDon.add(createLabel("Trạng thái:"), gbcHD);
        gbcHD.gridx = 1;
        gbcHD.weightx = 0.7;
        pnlHoaDon.add(lblTrangThaiHD, gbcHD);

        JPanel pnlHoaDonBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        pnlHoaDonBtns.setOpaque(false);
        pnlHoaDonBtns.add(btnTaoHoaDon);
        pnlHoaDonBtns.add(btnHuyHoaDon);

        gbcHD.gridx = 0;
        gbcHD.gridy = 2;
        gbcHD.gridwidth = 2;
        pnlHoaDon.add(pnlHoaDonBtns, gbcHD);
        gbcHD.gridwidth = 1;

        pnlHoaDon.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JPanel pnlKhachHang = createTitledPanel("KHÁCH HÀNG");
        pnlKhachHang.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        cboKhachHang = new JComboBox<>();
        cboKhachHang.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        btnThemNhanhKH = createStyledButton("+ Thêm KH", new Color(39, 174, 96));
        btnThemNhanhKH.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnThemNhanhKH.setPreferredSize(new Dimension(110, 30));

        lblTenKH = new JLabel("-");
        lblSDT = new JLabel("-");
        lblDiaChi = new JLabel("-");
        lblTenKH.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSDT.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDiaChi.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.25;
        pnlKhachHang.add(createLabel("Khách hàng:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        pnlKhachHang.add(cboKhachHang, gbc);
        gbc.gridx = 2;
        gbc.weightx = 0.25;
        pnlKhachHang.add(btnThemNhanhKH, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.25;
        gbc.gridwidth = 1;
        pnlKhachHang.add(createLabel("Tên KH:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.75;
        gbc.gridwidth = 2;
        pnlKhachHang.add(lblTenKH, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.25;
        gbc.gridwidth = 1;
        pnlKhachHang.add(createLabel("SĐT:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.75;
        gbc.gridwidth = 2;
        pnlKhachHang.add(lblSDT, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.25;
        gbc.gridwidth = 1;
        pnlKhachHang.add(createLabel("Địa chỉ:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.75;
        gbc.gridwidth = 2;
        pnlKhachHang.add(lblDiaChi, gbc);

        pnlKhachHang.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));

        JPanel pnlThanhToan = createTitledPanel("THANH TOÁN");
        pnlThanhToan.setLayout(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(6, 8, 6, 8);
        gbc2.fill = GridBagConstraints.HORIZONTAL;
        gbc2.anchor = GridBagConstraints.WEST;

        lblTongTien = createMoneyLabel("0");
        lblGiamGia = createMoneyLabel("0");
        lblPhaiTra = createMoneyLabel("0");
        lblPhaiTra.setForeground(new Color(192, 57, 43));
        lblPhaiTra.setFont(new Font("Segoe UI", Font.BOLD, 18));

        txtTienKhachDua = new JTextField("0");
        txtTienKhachDua.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtTienKhachDua.setHorizontalAlignment(JTextField.RIGHT);

        lblTienThua = createMoneyLabel("0");
        lblTienThua.setForeground(new Color(39, 174, 96));
        lblTienThua.setFont(new Font("Segoe UI", Font.BOLD, 16));

        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.weightx = 0.4;
        pnlThanhToan.add(createLabel("Tổng tiền:"), gbc2);
        gbc2.gridx = 1;
        gbc2.weightx = 0.6;
        pnlThanhToan.add(lblTongTien, gbc2);

        gbc2.gridx = 0;
        gbc2.gridy = 1;
        pnlThanhToan.add(createLabel("Giảm giá:"), gbc2);
        gbc2.gridx = 1;
        pnlThanhToan.add(lblGiamGia, gbc2);

        gbc2.gridx = 0;
        gbc2.gridy = 2;
        JLabel lblPhaiTraLabel = createLabel("PHẢI TRẢ:");
        lblPhaiTraLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        pnlThanhToan.add(lblPhaiTraLabel, gbc2);
        gbc2.gridx = 1;
        pnlThanhToan.add(lblPhaiTra, gbc2);

        gbc2.gridx = 0;
        gbc2.gridy = 3;
        pnlThanhToan.add(createLabel("Tiền khách đưa:"), gbc2);
        gbc2.gridx = 1;
        pnlThanhToan.add(txtTienKhachDua, gbc2);

        gbc2.gridx = 0;
        gbc2.gridy = 4;
        pnlThanhToan.add(createLabel("Tiền thừa:"), gbc2);
        gbc2.gridx = 1;
        pnlThanhToan.add(lblTienThua, gbc2);

        pnlThanhToan.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        pnlActions.setOpaque(false);
        pnlActions.setBorder(new EmptyBorder(5, 0, 5, 0));

        btnThanhToan = createStyledButton("THANH TOÁN", new Color(39, 174, 96));
        btnThanhToan.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnThanhToan.setPreferredSize(new Dimension(160, 42));

        btnLamMoi = createStyledButton("Làm mới", new Color(52, 152, 219));
        btnLamMoi.setPreferredSize(new Dimension(100, 38));

        btnDong = createStyledButton("Đóng", new Color(149, 165, 166));
        btnDong.setPreferredSize(new Dimension(100, 38));

        pnlActions.add(btnThanhToan);
        pnlActions.add(btnLamMoi);
        pnlActions.add(btnDong);
        pnlActions.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        rightPanel.add(pnlHoaDon);
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(pnlKhachHang);
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(pnlThanhToan);
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(pnlActions);
        rightPanel.add(Box.createVerticalGlue());

        splitPane.setLeftComponent(leftPanel);
        splitPane.setRightComponent(rightPanel);

        mainPanel.add(splitPane, BorderLayout.CENTER);
        setContentPane(mainPanel);

        bindEvents(btnGiamGia);
    }

    private void bindEvents(JButton btnGiamGia) {

        btnTaoHoaDon.addActionListener(e -> taoHoaDon());

        btnHuyHoaDon.addActionListener(e -> huyHoaDon());

        btnTimSach.addActionListener(e -> timSach());
        txtTimSach.addActionListener(e -> timSach());

        tblSach.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    themVaoGioHang();
                }
            }
        });

        btnXoaSP.addActionListener(e -> xoaKhoiGioHang());

        btnSuaSoLuong.addActionListener(e -> suaSoLuong());

        btnGiamGia.addActionListener(e -> giamGiaChoSP());

        cboKhachHang.addActionListener(e -> chonKhachHang());

        btnThemNhanhKH.addActionListener(e -> themNhanhKhachHang());

        txtTienKhachDua.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                tinhTienThua();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                tinhTienThua();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                tinhTienThua();
            }
        });

        btnThanhToan.addActionListener(e -> thanhToan());

        btnLamMoi.addActionListener(e -> lamMoi());

        btnDong.addActionListener(e -> dispose());
    }

    private void updateUIState() {
        boolean coHD = hoaDonDaTao;

        tblSach.setEnabled(coHD);
        btnXoaSP.setEnabled(coHD);
        btnSuaSoLuong.setEnabled(coHD);
        btnThanhToan.setEnabled(coHD);
        txtTienKhachDua.setEnabled(coHD);

        btnTaoHoaDon.setEnabled(!coHD);
        cboKhachHang.setEnabled(!coHD);
        btnThemNhanhKH.setEnabled(!coHD);

        btnHuyHoaDon.setEnabled(coHD);

        if (!coHD) {
            tblSach.setBackground(new Color(240, 240, 240));
        } else {
            tblSach.setBackground(Color.WHITE);
        }
    }

    private void taoHoaDon() {

        int khIdx = cboKhachHang.getSelectedIndex();
        if (khIdx <= 0) {
            XDialog.alert("Vui lòng chọn khách hàng trước khi tạo hóa đơn!");
            return;
        }
        KhachHang kh = danhSachKH.get(khIdx - 1);

        HoaDon hd = new HoaDon();
        hd.setMaNV(XAuth.nhanVien.getMaNV());
        hd.setMaKH(kh.getMaKH());
        hd.setMaPGG(null);
        hd.setNgayLap(new Date());
        hd.setTrangThai(0);

        int maHD = hoaDonService.create(hd);
        if (maHD <= 0) {
            XDialog.alert("Lỗi tạo hóa đơn! Vui lòng thử lại.");
            return;
        }

        currentMaHD = maHD;
        hoaDonDaTao = true;

        lblMaHD.setText("HD-" + maHD);
        lblMaHD.setForeground(new Color(41, 128, 185));
        lblTrangThaiHD.setText("⬤ Đang xử lý");
        lblTrangThaiHD.setForeground(new Color(243, 156, 18));

        updateUIState();
        XDialog.alert("Tạo hóa đơn thành công!\nMã HĐ: " + maHD + "\nBây giờ hãy thêm sản phẩm vào giỏ hàng.");
    }

    private void huyHoaDon() {
        if (!hoaDonDaTao)
            return;

        if (!XDialog.confirm(
                "Bạn có chắc muốn HỦY hóa đơn HD-" + currentMaHD + "?\nTất cả sản phẩm trong giỏ sẽ bị xóa.")) {
            return;
        }

        List<HoaDonChiTiet> chiTietList = hoaDonChiTietService.getChiTietByHoaDonId(currentMaHD);
        for (HoaDonChiTiet ct : chiTietList) {
            hoaDonChiTietService.delete(ct.getMaHDCT());
        }

        hoaDonService.updateTrangThai(currentMaHD, -1);

        resetHoaDon();
        XDialog.alert("Đã hủy hóa đơn!");
    }

    private void themNhanhKhachHang() {

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 5, 4, 5);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        JTextField txtTenKH = new JTextField(20);
        JTextField txtSDT = new JTextField(20);
        JTextField txtEmail = new JTextField(20);
        JTextField txtDiaChi = new JTextField(20);
        JComboBox<String> cboGioiTinh = new JComboBox<>(new String[] { "Nam", "Nữ" });

        txtTenKH.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSDT.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDiaChi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cboGioiTinh.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        g.gridx = 0;
        g.gridy = 0;
        panel.add(new JLabel("Tên KH (*):"), g);
        g.gridx = 1;
        panel.add(txtTenKH, g);

        g.gridx = 0;
        g.gridy = 1;
        panel.add(new JLabel("Giới tính:"), g);
        g.gridx = 1;
        panel.add(cboGioiTinh, g);

        g.gridx = 0;
        g.gridy = 2;
        panel.add(new JLabel("SĐT (*):"), g);
        g.gridx = 1;
        panel.add(txtSDT, g);

        g.gridx = 0;
        g.gridy = 3;
        panel.add(new JLabel("Email:"), g);
        g.gridx = 1;
        panel.add(txtEmail, g);

        g.gridx = 0;
        g.gridy = 4;
        panel.add(new JLabel("Địa chỉ:"), g);
        g.gridx = 1;
        panel.add(txtDiaChi, g);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "THÊM NHANH KHÁCH HÀNG", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION)
            return;

        String tenKH = txtTenKH.getText().trim();
        String sdt = txtSDT.getText().trim();
        String email = txtEmail.getText().trim();
        String diaChi = txtDiaChi.getText().trim();
        boolean gioiTinh = cboGioiTinh.getSelectedIndex() == 0;

        if (tenKH.isEmpty()) {
            XDialog.alert("Tên khách hàng không được để trống!");
            return;
        }
        if (sdt.isEmpty()) {
            XDialog.alert("Số điện thoại không được để trống!");
            return;
        }
        if (!sdt.matches("\\d{10,11}")) {
            XDialog.alert("Số điện thoại phải có 10-11 chữ số!");
            return;
        }

        KhachHang kh = new KhachHang();
        kh.setTenKH(tenKH);
        kh.setGioiTinh(gioiTinh);
        kh.setSdt(sdt);
        kh.setEmail(email);
        kh.setDiaChi(diaChi);

        try {
            khachHangDAO.insert(kh);
            XDialog.alert("Thêm khách hàng thành công!\nTên: " + tenKH);

            loadKhachHang();

            cboKhachHang.setSelectedIndex(cboKhachHang.getItemCount() - 1);

        } catch (Exception e) {
            e.printStackTrace();
            XDialog.alert("Lỗi thêm khách hàng: " + e.getMessage());
        }
    }

    private void loadKhachHang() {
        danhSachKH = khachHangDAO.selectAll();
        cboKhachHang.removeAllItems();
        cboKhachHang.addItem("-- Chọn khách hàng --");
        for (KhachHang kh : danhSachKH) {
            cboKhachHang.addItem(kh.getMaKH() + " - " + kh.getTenKH());
        }
    }

    private void loadAllSach() {
        List<Sach> list = sachService.getAll();
        fillTableSach(list);
    }

    private void fillTableSach(List<Sach> list) {
        modelSach.setRowCount(0);
        for (Sach s : list) {
            modelSach.addRow(new Object[] {
                    s.getMaS(),
                    s.getTenTieuDe(),
                    moneyFormat.format(s.getGia()),
                    s.getSoLuong()
            });
        }
    }

    private void timSach() {
        String keyword = txtTimSach.getText().trim();
        List<Sach> list;
        if (keyword.isEmpty()) {
            list = sachService.getAll();
        } else {
            list = sachService.findByName(keyword);
        }
        fillTableSach(list);
    }

    private void themVaoGioHang() {

        if (!hoaDonDaTao) {
            XDialog.alert("Vui lòng TẠO HÓA ĐƠN trước khi thêm sản phẩm!\n(Chọn khách hàng → Nhấn \"Tạo hóa đơn\")");
            return;
        }

        int row = tblSach.getSelectedRow();
        if (row < 0) {
            XDialog.alert("Vui lòng chọn sách để thêm vào giỏ!");
            return;
        }

        String maS = modelSach.getValueAt(row, 0).toString();
        String tenSach = modelSach.getValueAt(row, 1).toString();
        String giaStr = modelSach.getValueAt(row, 2).toString().replace(",", "").replace(".", "");
        int tonKho = Integer.parseInt(modelSach.getValueAt(row, 3).toString());

        if (tonKho <= 0) {
            XDialog.alert("Sách này đã hết hàng!");
            return;
        }

        String slStr = JOptionPane.showInputDialog(this,
                "Nhập số lượng cho: " + tenSach + "\n(Tồn kho: " + tonKho + ")",
                "Số lượng", JOptionPane.QUESTION_MESSAGE);
        if (slStr == null || slStr.trim().isEmpty())
            return;

        int soLuong;
        try {
            soLuong = Integer.parseInt(slStr.trim());
        } catch (NumberFormatException ex) {
            XDialog.alert("Số lượng phải là số nguyên!");
            return;
        }
        if (soLuong <= 0) {
            XDialog.alert("Số lượng phải > 0!");
            return;
        }
        int slDaCo = 0;
        CartItem existingItem = null;
        for (CartItem item : gioHang) {
            if (item.maS.equals(maS)) {
                slDaCo = item.soLuong;
                existingItem = item;
                break;
            }
        }

        if (slDaCo + soLuong > tonKho) {
            XDialog.alert("Tồn kho không đủ! Tồn kho: " + tonKho + ", đã trong giỏ: " + slDaCo);
            return;
        }

        double donGia = Double.parseDouble(giaStr);

        if (existingItem != null) {
            existingItem.soLuong += soLuong;
        } else {
            gioHang.add(new CartItem(maS, tenSach, soLuong, donGia, 0, tonKho));
        }

        refreshGioHang();
    }

    private void xoaKhoiGioHang() {
        int row = tblGioHang.getSelectedRow();
        if (row < 0) {
            XDialog.alert("Vui lòng chọn sản phẩm cần xóa!");
            return;
        }
        if (XDialog.confirm("Xóa sản phẩm này khỏi giỏ hàng?")) {
            gioHang.remove(row);
            refreshGioHang();
        }
    }

    private void suaSoLuong() {
        int row = tblGioHang.getSelectedRow();
        if (row < 0) {
            XDialog.alert("Vui lòng chọn sản phẩm cần sửa số lượng!");
            return;
        }

        CartItem item = gioHang.get(row);
        String slStr = JOptionPane.showInputDialog(this,
                "Nhập số lượng mới cho: " + item.tenSach + "\n(Tồn kho: " + item.tonKho + ")",
                String.valueOf(item.soLuong));
        if (slStr == null || slStr.trim().isEmpty())
            return;

        try {
            int newSL = Integer.parseInt(slStr.trim());
            if (newSL <= 0) {
                XDialog.alert("Số lượng phải > 0!");
                return;
            }
            if (newSL > item.tonKho) {
                XDialog.alert("Tồn kho không đủ! Tồn kho: " + item.tonKho);
                return;
            }
            item.soLuong = newSL;
            refreshGioHang();
        } catch (NumberFormatException ex) {
            XDialog.alert("Số lượng phải là số nguyên!");
        }
    }

    private void giamGiaChoSP() {
        int row = tblGioHang.getSelectedRow();
        if (row < 0) {
            XDialog.alert("Vui lòng chọn sản phẩm cần giảm giá!");
            return;
        }

        CartItem item = gioHang.get(row);
        String ggStr = JOptionPane.showInputDialog(this,
                "Nhập số tiền giảm giá cho: " + item.tenSach,
                String.valueOf((int) item.giamGia));
        if (ggStr == null || ggStr.trim().isEmpty())
            return;

        try {
            double newGG = Double.parseDouble(ggStr.trim());
            if (newGG < 0) {
                XDialog.alert("Giảm giá không được âm!");
                return;
            }
            if (newGG >= item.soLuong * item.donGia) {
                XDialog.alert("Giảm giá không thể lớn hơn hoặc bằng thành tiền!");
                return;
            }
            item.giamGia = newGG;
            refreshGioHang();
        } catch (NumberFormatException ex) {
            XDialog.alert("Giảm giá phải là số!");
        }
    }

    private void chonKhachHang() {
        int idx = cboKhachHang.getSelectedIndex();
        if (idx <= 0) {
            lblTenKH.setText("-");
            lblSDT.setText("-");
            lblDiaChi.setText("-");
            return;
        }
        KhachHang kh = danhSachKH.get(idx - 1);
        lblTenKH.setText(kh.getTenKH());
        lblSDT.setText(kh.getSdt() != null ? kh.getSdt() : "-");
        lblDiaChi.setText(kh.getDiaChi() != null ? kh.getDiaChi() : "-");
    }

    private void refreshGioHang() {
        modelGioHang.setRowCount(0);
        double tongTien = 0;
        double tongGiamGia = 0;

        for (CartItem item : gioHang) {
            double thanhTien = item.thanhTien();
            modelGioHang.addRow(new Object[] {
                    item.maS,
                    item.tenSach,
                    item.soLuong,
                    moneyFormat.format(item.donGia),
                    moneyFormat.format(item.giamGia),
                    moneyFormat.format(thanhTien)
            });
            tongTien += item.soLuong * item.donGia;
            tongGiamGia += item.giamGia;
        }

        double phaiTra = tongTien - tongGiamGia;
        lblTongTien.setText(moneyFormat.format(tongTien) + " đ");
        lblGiamGia.setText(moneyFormat.format(tongGiamGia) + " đ");
        lblPhaiTra.setText(moneyFormat.format(phaiTra) + " đ");

        tinhTienThua();
    }

    private void tinhTienThua() {
        try {
            String phaiTraStr = lblPhaiTra.getText().replace(" đ", "").replace(",", "").replace(".", "");
            double phaiTra = Double.parseDouble(phaiTraStr);
            String tienDuaStr = txtTienKhachDua.getText().trim().replace(",", "").replace(".", "");
            if (tienDuaStr.isEmpty())
                tienDuaStr = "0";
            double tienDua = Double.parseDouble(tienDuaStr);
            double tienThua = tienDua - phaiTra;
            if (tienThua >= 0) {
                lblTienThua.setText(moneyFormat.format(tienThua) + " đ");
                lblTienThua.setForeground(new Color(39, 174, 96));
            } else {
                lblTienThua.setText("-" + moneyFormat.format(Math.abs(tienThua)) + " đ");
                lblTienThua.setForeground(new Color(192, 57, 43));
            }
        } catch (NumberFormatException e) {
            lblTienThua.setText("0 đ");
        }
    }

    private void thanhToan() {
        if (!hoaDonDaTao || currentMaHD <= 0) {
            XDialog.alert("Chưa có hóa đơn! Vui lòng tạo hóa đơn trước.");
            return;
        }

        if (gioHang.isEmpty()) {
            XDialog.alert("Giỏ hàng trống! Vui lòng thêm sách.");
            return;
        }

        int khIdx = cboKhachHang.getSelectedIndex();
        if (khIdx <= 0) {
            XDialog.alert("Vui lòng chọn khách hàng!");
            return;
        }
        KhachHang kh = danhSachKH.get(khIdx - 1);

        double phaiTra = 0;
        for (CartItem item : gioHang) {
            phaiTra += item.thanhTien();
        }

        double tienDua;
        try {
            String tienDuaStr = txtTienKhachDua.getText().trim().replace(",", "").replace(".", "");
            tienDua = Double.parseDouble(tienDuaStr);
        } catch (NumberFormatException e) {
            XDialog.alert("Tiền khách đưa không hợp lệ!");
            return;
        }

        if (tienDua < phaiTra) {
            XDialog.alert("Tiền khách đưa không đủ!\nPhải trả: " + moneyFormat.format(phaiTra) + " đ\nKhách đưa: "
                    + moneyFormat.format(tienDua) + " đ");
            return;
        }

        double tienThua = tienDua - phaiTra;
        String confirmMsg = "XÁC NHẬN THANH TOÁN\n"
                + "───────────────────\n"
                + "Mã hóa đơn: HD-" + currentMaHD + "\n"
                + "Khách hàng: " + kh.getTenKH() + "\n"
                + "Số SP: " + gioHang.size() + "\n"
                + "Tổng tiền: " + moneyFormat.format(phaiTra) + " đ\n"
                + "Tiền khách đưa: " + moneyFormat.format(tienDua) + " đ\n"
                + "Tiền thừa: " + moneyFormat.format(tienThua) + " đ\n"
                + "───────────────────\n"
                + "Bạn có chắc chắn muốn thanh toán?";

        if (!XDialog.confirm(confirmMsg))
            return;

        try {

            boolean allSuccess = true;
            for (CartItem item : gioHang) {
                HoaDonChiTiet ct = new HoaDonChiTiet(currentMaHD, item.maS, item.soLuong, item.donGia, item.giamGia);
                hoaDonChiTietService.addOrUpdate(ct);

                boolean updated = sachService.updateSoLuong(item.maS, item.soLuong);
                if (!updated) {
                    allSuccess = false;
                    XDialog.alert("Lỗi trừ tồn kho cho sách: " + item.tenSach);
                }
            }

            hoaDonService.updateTrangThai(currentMaHD, 1);

            if (allSuccess) {
                XDialog.alert("THANH TOÁN THÀNH CÔNG!\n"
                        + "Mã hóa đơn: HD-" + currentMaHD + "\n"
                        + "Khách hàng: " + kh.getTenKH() + "\n"
                        + "Tổng tiền: " + moneyFormat.format(phaiTra) + " đ\n"
                        + "Tiền thừa: " + moneyFormat.format(tienThua) + " đ");
            } else {
                XDialog.alert("Thanh toán hoàn tất nhưng có lỗi trừ kho.\nMã hóa đơn: HD-" + currentMaHD);
            }

            lamMoi();

        } catch (Exception e) {
            e.printStackTrace();
            XDialog.alert("Lỗi thanh toán: " + e.getMessage());
        }
    }

    private void resetHoaDon() {
        currentMaHD = -1;
        hoaDonDaTao = false;
        gioHang.clear();
        refreshGioHang();

        lblMaHD.setText("Chưa tạo");
        lblMaHD.setForeground(new Color(192, 57, 43));
        lblTrangThaiHD.setText("⬤ Chưa có hóa đơn");
        lblTrangThaiHD.setForeground(new Color(149, 165, 166));

        updateUIState();
    }

    private void lamMoi() {
        resetHoaDon();
        cboKhachHang.setSelectedIndex(0);
        txtTienKhachDua.setText("0");
        txtTimSach.setText("");
        loadAllSach();
    }

    private JPanel createTitledPanel(String title) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 200), 1),
                title,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(25, 25, 112));
        panel.setBorder(BorderFactory.createCompoundBorder(
                border,
                new EmptyBorder(5, 8, 5, 8)));
        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(50, 50, 50));
        return lbl;
    }

    private JLabel createMoneyLabel(String text) {
        JLabel lbl = new JLabel(text + " đ");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setHorizontalAlignment(SwingConstants.RIGHT);
        return lbl;
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(90, 32));

        Color hoverBg = bg.brighter();
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverBg);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }
}
