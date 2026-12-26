package io.wispforest.owosentinel;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/owo-sentinel-0.11.0+1.20.jar:io/wispforest/owosentinel/SentinelWindow.class */
public class SentinelWindow {
    public static void open() throws Exception {
        System.setProperty("awt.useSystemAAFontSettings", "lcd");
        System.setProperty("swing.aatext", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        for (UIManager.LookAndFeelInfo laf : UIManager.getInstalledLookAndFeels()) {
            if ("GTK+".equals(laf.getName())) {
                UIManager.setLookAndFeel(laf.getClassName());
            }
        }
        JFrame window = new JFrame("oωo-sentinel");
        window.setVisible(false);
        BufferedImage owoIconImage = ImageIO.read(OwoSentinel.class.getClassLoader().getResourceAsStream("owo_sentinel_icon.png"));
        window.setIconImage(owoIconImage);
        window.setMinimumSize(new Dimension(0, 250));
        window.setDefaultCloseOperation(3);
        window.addWindowListener(new WindowAdapter() { // from class: io.wispforest.owosentinel.SentinelWindow.1
            public void windowClosed(WindowEvent e10) {
                System.exit(0);
            }
        });
        window.setLocationByPlatform(true);
        JLabel titleLabel = new JLabel("oωo-lib is required to run the following mods", new ImageIcon(owoIconImage), 2);
        titleLabel.setFont(titleLabel.getFont().deriveFont(titleLabel.getFont().getSize() * 1.25f));
        titleLabel.setHorizontalAlignment(0);
        titleLabel.setBorder(new EmptyBorder(0, 15, 0, 15));
        window.getContentPane().add(titleLabel, "North");
        String dependents = "<html><center><b>" + String.join("<br>", OwoSentinel.listOwoDependents()) + "<p>\u200b";
        JLabel dependentsLabel = new JLabel(dependents);
        Font defaultDepFont = dependentsLabel.getFont();
        dependentsLabel.setFont(defaultDepFont.deriveFont(defaultDepFont.getSize() * 1.1f));
        dependentsLabel.setHorizontalAlignment(0);
        window.getContentPane().add(dependentsLabel, "Center");
        JPanel buttonsPanel = new JPanel();
        JButton downloadButton = new JButton("Download and install");
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        downloadButton.addActionListener(e10 -> {
            downloadButton.setEnabled(false);
            downloadButton.add(progressBar);
            downloadButton.updateUI();
            titleLabel.setText("Installing oωo-lib");
            window.getContentPane().remove(dependentsLabel);
            JTextArea logBox = new JTextArea();
            logBox.setEditable(false);
            logBox.setMargin(new Insets(15, 15, 15, 15));
            JScrollPane scrollPane = new JScrollPane(logBox);
            scrollPane.setBorder(new EmptyBorder(0, 15, 0, 15));
            window.getContentPane().add(scrollPane, "Center");
            DownloadTask task = new DownloadTask(s3 -> {
                OwoSentinel.LOGGER.info(s3);
                logBox.setText(logBox.getText() + (logBox.getText().isBlank() ? "" : "\n") + s3);
                scrollPane.getVerticalScrollBar().setValue(scrollPane.getVerticalScrollBar().getMaximum());
            }, () -> {
                progressBar.setVisible(false);
                titleLabel.setText("");
                downloadButton.setText("Installed");
            });
            task.execute();
        });
        JButton whatIsThisButton = new JButton("What is this?");
        whatIsThisButton.addActionListener(e11 -> {
            String[] options = {"Open GitHub", "OK"};
            int selection = JOptionPane.showOptionDialog(window, OwoSentinel.OWO_EXPLANATION, "oωo-sentinel", 0, 1, new ImageIcon(owoIconImage), options, options[0]);
            if (selection == 0 && Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                try {
                    Desktop.getDesktop().browse(URI.create("https://github.com/wisp-forest/owo-lib"));
                } catch (IOException e11) {
                }
            }
        });
        JButton exitButton = new JButton("Close");
        exitButton.addActionListener(e12 -> {
            window.dispose();
        });
        buttonsPanel.add(downloadButton);
        buttonsPanel.add(whatIsThisButton);
        buttonsPanel.add(exitButton);
        window.getContentPane().add(buttonsPanel, "South");
        window.pack();
        window.setVisible(true);
        window.requestFocus();
        synchronized (SentinelWindow.class) {
            SentinelWindow.class.wait();
        }
    }
}
