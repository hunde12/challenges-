package chapter2_challenge_applet;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class BouncingTextApplet extends Applet implements Runnable {
    private Thread thread;
    private int x = 0;
    private String text = "YourName"; 
    private boolean running = false;

    @Override
    public void init() {
        setSize(400, 200);
        setBackground(Color.BLACK);
    }

    @Override
    public void start() {
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void stop() {
        running = false;
        thread = null;
    }

    @Override
    public void run() {
        while (running) {
            x += 10; // Move text horizontally
            if (x > getWidth()) {
                x = 0; // Reset position when reaching edge
            }

            repaint();

            try {
                Thread.sleep(100); // Pause for 0.1 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.CYAN);
        g.drawString(text, x, 100);
    }
}