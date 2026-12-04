package org.example;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class GaleriHewan extends JFrame {

    private final JPanel panelUtama;
    private final Border borderAwal =
            BorderFactory.createEmptyBorder(2, 2, 2, 2);

    public GaleriHewan() {
        super("Galeri Hewan");

        setSize(750, 480);
        setLayout(new BorderLayout(8, 8));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception exception) {
            System.err.println(exception.getMessage());
        }

        panelUtama = new JPanel(new BorderLayout(8, 8));
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        panelUtama.setBackground(Color.WHITE);

        buatMenuBar();
        buatPanelHewan();
        buatTombolSapaan();

        add(panelUtama, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                konfirmasiKeluar();
            }
        });
    }

    private void buatMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemSapaSemua =
                new JMenuItem("Sapa Semua Hewan");

        itemSapaSemua.setAccelerator(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_S,
                        InputEvent.CTRL_DOWN_MASK
                )
        );

        itemSapaSemua.addActionListener(event ->
                JOptionPane.showMessageDialog(
                        this,
                        "Semua hewan senang disapa olehmu!",
                        "Sapaan",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        menuFile.add(itemSapaSemua);
        menuFile.addSeparator();

        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.addActionListener(event -> konfirmasiKeluar());
        menuFile.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemCaraInteraksi =
                new JMenuItem("Cara Interaksi");

        itemCaraInteraksi.setAccelerator(
                KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0)
        );

        itemCaraInteraksi.addActionListener(event ->
                JOptionPane.showMessageDialog(
                        this,
                        "1. Arahkan kursor ke gambar.\n"
                                + "2. Klik gambar untuk menyapa hewan.\n"
                                + "3. Tekan tombol Sapa Mereka!",
                        "Petunjuk",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        menuBantuan.add(itemCaraInteraksi);
        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);
    }

    private void buatPanelHewan() {
        JPanel panelKartu =
                new JPanel(new GridLayout(1, 3, 12, 12));

        panelKartu.setBackground(Color.WHITE);
        panelKartu.setBorder(
                BorderFactory.createEmptyBorder(20, 40, 20, 40)
        );

        panelKartu.add(
                buatKartuHewan(
                        "Anjing",
                        "dog.png",
                        "Guk Guk",
                        "Woof! Aku senang bertemu denganmu."
                )
        );

        panelKartu.add(
                buatKartuHewan(
                        "Kucing",
                        "cat.png",
                        "Meow Meow",
                        "Meow! Salam hangat untukmu."
                )
        );

        panelKartu.add(
                buatKartuHewan(
                        "Hamster",
                        "hamster.png",
                        "Ciittt Cittt",
                        "Cittt! Senang disapa."
                )
        );

        panelUtama.add(panelKartu, BorderLayout.CENTER);
    }

    private JPanel buatKartuHewan(
            String nama,
            String namaFile,
            String suara,
            String pesan
    ) {
        JPanel kartu = new JPanel(new BorderLayout(4, 8));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        JLabel labelGambar =
                new JLabel("", SwingConstants.CENTER);

        labelGambar.setPreferredSize(new Dimension(190, 190));
        labelGambar.setBorder(borderAwal);
        labelGambar.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        muatGambar(labelGambar, namaFile);

        JLabel labelSuara =
                new JLabel(suara, SwingConstants.CENTER);

        labelSuara.setFont(
                labelSuara.getFont().deriveFont(Font.BOLD)
        );

        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                labelGambar.setBorder(
                        BorderFactory.createLineBorder(Color.BLUE, 2)
                );
                labelSuara.setForeground(Color.BLUE);
                labelSuara.setText(suara + "!");
            }

            @Override
            public void mouseExited(MouseEvent event) {
                labelGambar.setBorder(borderAwal);
                labelSuara.setForeground(
                        UIManager.getColor("Label.foreground")
                );
                labelSuara.setText(suara);
            }

            @Override
            public void mouseClicked(MouseEvent event) {
                JOptionPane.showMessageDialog(
                        GaleriHewan.this,
                        nama + " berkata: \"" + pesan + "\"",
                        "Sapa " + nama,
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        JLabel labelNama =
                new JLabel(nama, SwingConstants.CENTER);

        JPanel panelLabel =
                new JPanel(new GridLayout(2, 1, 2, 2));

        panelLabel.setBackground(Color.WHITE);
        panelLabel.add(labelNama);
        panelLabel.add(labelSuara);

        kartu.add(labelGambar, BorderLayout.CENTER);
        kartu.add(panelLabel, BorderLayout.SOUTH);

        return kartu;
    }

    private void muatGambar(JLabel labelGambar, String namaFile) {
        String path = "/" + namaFile;
        java.net.URL urlGambar = getClass().getResource(path);

        if (urlGambar == null) {
            labelGambar.setText("Gambar tidak ditemukan: " + namaFile);
            return;
        }

        try {
            BufferedImage gambarAsli = ImageIO.read(urlGambar);

            if (gambarAsli == null) {
                labelGambar.setText("Gambar tidak valid");
                return;
            }

            Image gambarUbah = gambarAsli.getScaledInstance(
                    190, 190, Image.SCALE_SMOOTH
            );

            labelGambar.setIcon(new ImageIcon(gambarUbah));
            labelGambar.setText("");

        } catch (IOException exception) {
            labelGambar.setText("Gagal memuat gambar");
        }
    }

    private void buatTombolSapaan() {
        JButton tombolSapa =
                new JButton("Sapa Mereka!");

        tombolSapa.setFont(
                tombolSapa.getFont().deriveFont(Font.BOLD)
        );

        tombolSapa.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        tombolSapa.addActionListener(event ->
                JOptionPane.showMessageDialog(
                        this,
                        "Anjing: Guk Guk!\n"
                                + "Kucing: Meow Meow!\n"
                                + "Hamster: Ciittt Cittt!\n"
                                + "Semua hewan senang disapa olehmu!",
                        "Sapaan Terkirim",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        panelUtama.add(tombolSapa, BorderLayout.SOUTH);
    }

    private void konfirmasiKeluar() {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GaleriHewan aplikasi = new GaleriHewan();
            aplikasi.setVisible(true);
        });
    }
}
