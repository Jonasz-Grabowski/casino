package roulette;

import javax.sound.sampled.Line;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class ChartsView extends JFrame {

    public ChartsView(List<List<Long>> allCharts) {
        setTitle("10 wykresów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 10)); // 10 obok siebie
        Border lineBorder = BorderFactory.createLineBorder(Color.black);
        for (List<Long> chart : allCharts) {
            List<Point> points = new ArrayList<>();
            for (int i = 0; i < chart.size(); i++) {
                points.add(new Point(i, chart.get(i).intValue()));
            }
            JPanel panel = new ChartPanel(points);
            panel.setBorder(lineBorder);
            add(panel);
        }

        setSize(1600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------------- WYKRES ----------------
    static class ChartPanel extends JPanel {
        private final List<Point> points;

        public ChartPanel(List<Point> points) {
            this.points = points;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (points == null || points.size() < 2) return;

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // znajdź minimum i maksimum
            int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
            int minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;

            for (Point p : points) {
                if (p.x < minX) minX = p.x;
                if (p.x > maxX) maxX = p.x;
                if (p.y < minY) minY = p.y;
                if (p.y > maxY) maxY = p.y;
            }

            double scaleX = (double) w / (maxX - minX);
            double scaleY = (double) h / (maxY - minY);

            // rysowanie linii
            g2.setColor(Color.BLUE);
            for (int i = 1; i < points.size(); i++) {
                int x1 = (int) ((points.get(i - 1).x - minX) * scaleX);
                int y1 = h - (int) ((points.get(i - 1).y - minY) * scaleY);

                int x2 = (int) ((points.get(i).x - minX) * scaleX);
                int y2 = h - (int) ((points.get(i).y - minY) * scaleY);

                g2.drawLine(x1, y1, x2, y2);
            }

        }
    }


}
