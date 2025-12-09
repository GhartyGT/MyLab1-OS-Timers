import java.awt.*;
import javax.swing.*;
import java.util.*;

public class MyTimerApp extends JFrame {
    private JLabel label1, label2, label3;

    public MyTimerApp() {
        setTitle("Лаба 1 — Таймеры (Влад)");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        label1 = new JLabel("Таймер 1: жду 7 секунд...");
        label2 = new JLabel("Таймер 2: жду 15 секунд от старта...");
        label3 = new JLabel("Таймер 3: периодический — 0");

        add(label1); add(label2); add(label3);

        // Таймер 1 — однократный через 7 сек + beep
        new java.util.Timer().schedule(new TimerTask() {
            public void run() {
                label1.setText("Таймер 1: Прошло 7 сек! BEEP!");
                Toolkit.getDefaultToolkit().beep();
                System.out.println("Таймер 1 сработал");
                cancel();
            }
        }, 7000);

        // Таймер 2 — в конкретное время (+15 сек)
        java.util.Timer t2 = new java.util.Timer();
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.SECOND, 15);
        t2.schedule(new TimerTask() {
            public void run() {
                label2.setText("Таймер 2: Время пришло!");
                System.out.println("Таймер 2 сработал");
                t2.cancel();
            }
        }, cal.getTime());

        // Таймер 3 — каждые 3 сек, 4 раза
        new java.util.Timer().scheduleAtFixedRate(new TimerTask() {
            int count = 0;
            public void run() {
                count++;
                label3.setText("Таймер 3: итерация " + count);
                System.out.println("Таймер 3: итерация " + count);
                if (count >= 4) cancel();
            }
        }, 0, 3000);

        setVisible(true);
    }

    public static void main(String[] args) {
        new MyTimerApp();
    }
}
