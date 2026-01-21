import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab6_4 {

    public static void main(String[] args) {
        // ใช้ invokeLater เพื่อความปลอดภัยของ Thread ใน Swing
        SwingUtilities.invokeLater(() -> {
            // 1. สร้างหน้าต่างหลัก
            JFrame f = new JFrame("Image Viewer");
            f.setSize(300, 250);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);

            // 2. โหลดรูปภาพต้นฉบับ
            String path = "D:/68160157/v3..jpg"; // ตรวจสอบ Path ให้ถูกต้อง
            ImageIcon originalIcon = new ImageIcon(path);

            // 3. ปรับขนาดรูปภาพสำหรับแสดงบนปุ่ม (Thumbnail)
            Image img = originalIcon.getImage();
            Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            ImageIcon thumbIcon = new ImageIcon(scaledImg);

            // 4. สร้างปุ่ม
            JButton b1 = new JButton(thumbIcon);
            b1.setPreferredSize(new Dimension(150, 150));

            // 5. เหตุการณ์เมื่อคลิกปุ่ม: เปิดหน้าต่างใหม่เพื่อโชว์รูปใหญ่
            b1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showBigImage(f, originalIcon);
                }
            });

            f.setLayout(new FlowLayout());
            f.add(b1);
            f.setVisible(true);
        });
    }

    // Method สำหรับสร้างหน้าต่างใหม่เพื่อแสดงรูปใหญ่
    private static void showBigImage(JFrame parent, ImageIcon icon) {
        JDialog detailWindow = new JDialog(parent, "Full Size Image", true);

        // ใช้ JLabel เพื่อแสดงรูปภาพ
        JLabel label = new JLabel(icon);

        // เพิ่ม JScrollPane เผื่อในกรณีที่รูปใหญ่กว่าหน้าจอ
        JScrollPane scrollPane = new JScrollPane(label);

        detailWindow.add(scrollPane);
        detailWindow.pack(); // ปรับขนาดหน้าต่างให้พอดีกับรูปภาพ

        // กำหนดขนาดสูงสุดไม่ให้เกินหน้าจอ (Optional)
        if (detailWindow.getWidth() > 800 || detailWindow.getHeight() > 600) {
            detailWindow.setSize(800, 600);
        }

        detailWindow.setLocationRelativeTo(parent);
        detailWindow.setVisible(true);
    }
}