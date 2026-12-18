package MVC.View;

import MVC.Controller.AsymmetricController;
import MVC.Controller.HashController;
import MVC.Controller.SymmetricController;
import MVC.Model.AsymmetricCipher;
import MVC.Model.HashCipher;
import MVC.Model.SymmetricCipher;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainView extends JFrame {
    CardLayout cardLayout = new CardLayout();
    JPanel panel = new JPanel(cardLayout);
    JPanel panelMenu = new JPanel();
    JPanel panelDoiXung = new JPanel();
    JPanel panelBatDoiXung = new JPanel();
    JPanel panelBam = new JPanel();
    JPanel menuContent = new JPanel();
    JPanel panelSymmetric;
    JPanel panelAsymmetric;
    JPanel panelHash;

    ViewSymmetric viewSymmetric = new ViewSymmetric();
    SymmetricCipher symmetricCipher = new SymmetricCipher();
    ViewAsymmetric viewAsymmetric = new ViewAsymmetric();
    AsymmetricCipher asymmetricCipher = new AsymmetricCipher();
    ViewHash hashView = new ViewHash();
    HashCipher hashCipher = new HashCipher();

    public MainView(){
        menuContent.setLayout(new BoxLayout(menuContent, BoxLayout.Y_AXIS));
        panelMenu.setLayout(new BorderLayout());
        this.setSize(950, 600);
        this.setTitle("SecurityApp");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelDoiXung.setLayout(new BoxLayout(panelDoiXung, BoxLayout.X_AXIS));
        panelDoiXung.setBorder(BorderFactory.createTitledBorder("Mã hoá Đối xứng"));
        panelDoiXung.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        JButton btnSymmetric = new JButton("Symmetric");
        panelDoiXung.add(btnSymmetric);
        menuContent.add(panelDoiXung);

        panelBatDoiXung.setLayout(new BoxLayout(panelBatDoiXung, BoxLayout.X_AXIS));
        panelBatDoiXung.setBorder(BorderFactory.createTitledBorder("Mã hoá Bất Đối xứng"));
        panelBatDoiXung.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        JButton btnAsymmetric = new JButton("Asymmetric");
        panelBatDoiXung.add(btnAsymmetric);
        menuContent.add(panelBatDoiXung);

        panelBam.setLayout(new BoxLayout(panelBam, BoxLayout.X_AXIS));
        panelBam.setBorder(BorderFactory.createTitledBorder("Hàm băm"));
        panelBam.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        JButton btnHash = new JButton("Hash");
        panelBam.add(btnHash);
        menuContent.add(panelBam);

        panelMenu.add(menuContent, BorderLayout.NORTH);
        panel.add(panelMenu, "menu");

        panelSymmetric = viewSymmetric;
        panel.add(panelSymmetric, "symmetric");
        new SymmetricController(symmetricCipher, viewSymmetric, cardLayout, panel);

        panelAsymmetric = viewAsymmetric;
        panel.add(panelAsymmetric, "asymmetric");
        new AsymmetricController(asymmetricCipher, viewAsymmetric, cardLayout, panel);

        panelHash = hashView;
        panel.add(panelHash, "hash");
        new HashController(hashCipher, hashView, cardLayout, panel);

        btnSymmetric.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"symmetric");
            }
        });
        btnAsymmetric.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"asymmetric");
            }
        });
        btnHash.addActionListener(new ActionListener() { @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"hash");
            }
        });

        this.add(panel, BorderLayout.CENTER);

    }
}
