package bandsimulator.gui;

import bandsimulator.core.Gurt;
import bandsimulator.entity.FestivalKoncert;
import bandsimulator.entity.GarazovyKoncert;
import bandsimulator.entity.Muzikant;
import bandsimulator.entity.StadionovyKoncert;
import bandsimulator.exception.NeplatnyMuzikantException;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Grafické rozhranie simulátora kariéry hudobného gurtu.
 */
public class BandSimulatorGUI extends JFrame {
    private final Gurt gurt;
    private JLabel labelFanovia;
    private JLabel labelPeniaze;
    private JLabel labelFaza;
    private JLabel labelTyzden;
    private JLabel labelSkill;
    private JTextArea logArea;
    private DefaultListModel<String> memberModel;

    /**
     * Vytvorí hlavné okno simulátora pre zadaný gurt.
     *
     * @param gurt gurt, ktorého kariéra sa simuluje
     */
    public BandSimulatorGUI(Gurt gurt) {
        this.gurt = gurt;
        this.inicializuj();
    }

    private void inicializuj() {
        this.setTitle("Band Career Simulator — " + this.gurt.getNazov());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(750, 550);
        this.setLayout(new BorderLayout(5, 5));

        this.add(this.vytvorPanelInfo(), BorderLayout.NORTH);
        this.add(this.vytvorPanelStred(), BorderLayout.CENTER);
        this.add(this.vytvorPanelTlacidla(), BorderLayout.SOUTH);

        this.aktualizujPanel();
    }

    private JPanel vytvorPanelInfo() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 8, 4));
        panel.setBorder(BorderFactory.createTitledBorder(
            this.gurt.getNazov()));

        this.labelTyzden = new JLabel("0");
        this.labelFanovia = new JLabel("0");
        this.labelPeniaze = new JLabel("500.00 €");
        this.labelFaza = new JLabel("GARAZ");
        this.labelSkill = new JLabel("0");

        Font bold = new Font("SansSerif", Font.BOLD, 13);
        this.labelTyzden.setFont(bold);
        this.labelFanovia.setFont(bold);
        this.labelPeniaze.setFont(bold);
        this.labelFaza.setFont(bold);
        this.labelSkill.setFont(bold);

        panel.add(new JLabel("  Týždeň:"));
        panel.add(this.labelTyzden);
        panel.add(new JLabel("  Fanúšikovia:"));
        panel.add(this.labelFanovia);
        panel.add(new JLabel("  Peniaze:"));
        panel.add(this.labelPeniaze);
        panel.add(new JLabel("  Fáza / priem. skill:"));
        JPanel fazaSkill = new JPanel(new GridLayout(1, 2));
        fazaSkill.add(this.labelFaza);
        fazaSkill.add(this.labelSkill);
        panel.add(fazaSkill);

        return panel;
    }

    private JSplitPane vytvorPanelStred() {
        this.logArea = new JTextArea();
        this.logArea.setEditable(false);
        this.logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        this.logArea.setText("=== Band Career Simulator ===\n"
            + "Gurt: " + this.gurt.getNazov() + "\n\n");
        JScrollPane logScroll = new JScrollPane(this.logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Log udalostí"));

        this.memberModel = new DefaultListModel<>();
        JList<String> memberList = new JList<>(this.memberModel);
        memberList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane memberScroll = new JScrollPane(memberList);
        memberScroll.setBorder(BorderFactory.createTitledBorder("Členovia"));
        memberScroll.setPreferredSize(new Dimension(220, 0));

        this.aktualizujZoznamClenov();

        JSplitPane split = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT, logScroll, memberScroll);
        split.setResizeWeight(0.7);
        return split;
    }

    private JPanel vytvorPanelTlacidla() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        JButton btnTyzden = new JButton("Ďalší týždeň");
        JButton btnKoncert = new JButton("Naplánovať koncert");
        JButton btnClen = new JButton("Pridať člena");
        JButton btnLabel = new JButton("Podpísať zmluvu");

        btnTyzden.setBackground(new Color(70, 130, 180));
        btnTyzden.setForeground(Color.WHITE);
        btnTyzden.setOpaque(true);
        btnTyzden.setBorderPainted(false);

        btnTyzden.addActionListener(e -> this.simulujTyzden());
        btnKoncert.addActionListener(e -> this.pridajKoncert());
        btnClen.addActionListener(e -> this.pridajClena());
        btnLabel.addActionListener(e -> this.podpisatZmluvu());

        panel.add(btnTyzden);
        panel.add(btnKoncert);
        panel.add(btnClen);
        panel.add(btnLabel);

        return panel;
    }

    private void simulujTyzden() {
        this.gurt.simulujTyzden();
        this.aktualizujPanel();
        String sprava = this.gurt.getPoslednaSprava();
        this.logArea.append("[Týždeň " + this.gurt.getAktualnyTyzden() + "] "
            + (sprava.isEmpty() ? "Týždeň prešiel pokojne." : sprava) + "\n");
        this.logArea.setCaretPosition(this.logArea.getDocument().getLength());
        this.aktualizujZoznamClenov();
    }

    private void pridajKoncert() {
        String[] typy = {
            "Garážový  (50 miest, 5 €)",
            "Festivalový  (5 000 miest, 40 €)",
            "Štadiónový  (50 000 miest, 80 €)"
        };
        int volba = JOptionPane.showOptionDialog(
            this, "Vyber typ koncertu:", "Naplánovať koncert",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, typy, typy[0]);

        if (volba < 0) {
            return;
        }

        int tyzden = this.gurt.getAktualnyTyzden() + 2;
        String info;
        if (volba == 0) {
            this.gurt.pridajKoncert(new GarazovyKoncert(tyzden, this.gurt));
            info = "Garážový koncert naplánovaný na týždeň " + tyzden;
        } else if (volba == 1) {
            this.gurt.pridajKoncert(
                new FestivalKoncert("Unknown", tyzden, this.gurt));
            info = "Festivalový koncert naplánovaný na týždeň " + tyzden;
        } else {
            boolean tv = JOptionPane.showConfirmDialog(
                this, "Má koncert TV prenos? (+50 000 €)",
                "TV prenos", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
            this.gurt.pridajKoncert(
                new StadionovyKoncert(tv, tyzden, this.gurt));
            info = "Štadiónový koncert naplánovaný na týždeň " + tyzden
                + (tv ? " (s TV prenosom)" : "");
        }
        this.logArea.append("[Info] " + info + "\n");
    }

    private void pridajClena() {
        JTextField menoField = new JTextField();
        JTextField nastrojField = new JTextField("Gitara");
        JTextField skillField = new JTextField("10");

        Object[] message = {
            "Meno:", menoField,
            "Nástroj:", nastrojField,
            "Skill (1–100):", skillField
        };

        int option = JOptionPane.showConfirmDialog(
            this, message, "Pridať člena", JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String meno = menoField.getText().trim();
        String nastroj = nastrojField.getText().trim();
        int skill;

        try {
            skill = Integer.parseInt(skillField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Skill musí byť číslo!", "Chyba", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Muzikant m = new Muzikant(meno, nastroj, skill);
            this.gurt.pridajMuzikanta(m);
            this.logArea.append("[Info] Pridaný: " + m + "\n");
            this.aktualizujPanel();
            this.aktualizujZoznamClenov();
        } catch (NeplatnyMuzikantException e) {
            JOptionPane.showMessageDialog(this,
                e.getMessage(), "Neplatný vstup", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void podpisatZmluvu() {
        String[] moznosti = {
            "Hudobný label (royalty 15%, veľký)",
            "Independent label (royalty 10%, malý)"
        };
        int volba = JOptionPane.showOptionDialog(
            this, "Vyber typ zmluvy:", "Podpísať zmluvu",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, moznosti, moznosti[0]);

        if (volba < 0) {
            return;
        }

        if (volba == 0) {
            bandsimulator.label.HudebnyLabel label =
                new bandsimulator.label.HudebnyLabel("Sony Music", 0.15, true);
            label.podpis(this.gurt);
            this.logArea.append("[Zmluva] Podpísaná zmluva so Sony Music"
                + " (royalty 15%)\n");
        } else {
            bandsimulator.label.IndependentLabel label =
                new bandsimulator.label.IndependentLabel(0.10, 5);
            label.podpis(this.gurt);
            this.logArea.append("[Zmluva] Podpísaná zmluva s Independent"
                + " labelom (royalty 10%)\n");
        }
    }

    /**
     * Aktualizuje všetky informačné štítky v paneli podľa aktuálneho stavu gurtu.
     */
    public void aktualizujPanel() {
        this.labelTyzden.setText(
            String.valueOf(this.gurt.getAktualnyTyzden()));
        this.labelFanovia.setText(
            String.format("%,d", this.gurt.getFanovia()));
        this.labelPeniaze.setText(
            String.format("%,.2f €", this.gurt.getPeniaze()));
        this.labelFaza.setText(this.gurt.getFaza().name());
        this.labelSkill.setText(
            String.format("skill: %.1f", this.gurt.getPriemernySkill()));
    }

    private void aktualizujZoznamClenov() {
        this.memberModel.clear();
        for (Muzikant m : this.gurt.getMuzikanti()) {
            String riadok = (m.isAktivny() ? "" : "[OUT] ")
                + m.getMeno() + " — " + m.getNastroj()
                + "\n  skill:" + m.getSkill()
                + " energia:" + m.getEnergia()
                + " [" + m.getUroven().name() + "]";
            this.memberModel.addElement(riadok);
        }
    }
}
