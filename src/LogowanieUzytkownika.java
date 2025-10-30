import javax.swing.*;
import java.awt.*;

public class LogowanieUzytkownika extends JFrame {

    public LogowanieUzytkownika() {
        super("Logowanie Użytkownika");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLayout(new BorderLayout(10, 10));


        JPanel panelGorny = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelGorny.setBackground(new Color(173, 216, 230));
        JLabel etykietaTytul = new JLabel("Panel Logowania");
        etykietaTytul.setFont(new Font("Arial", Font.BOLD, 16));
        panelGorny.add(etykietaTytul);
        add(panelGorny, BorderLayout.NORTH);

        JTextArea poleTekstowe = new JTextArea("Tu sie logujesz");
        poleTekstowe.setFont(new Font("Arial", Font.PLAIN, 14));
        add(poleTekstowe, BorderLayout.CENTER);


        JPanel panelDolny = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton przyciskZaloguj = new JButton("Zaloguj");
        JButton przyciskAnuluj = new JButton("Anuluj");

        panelDolny.add(przyciskZaloguj);
        panelDolny.add(przyciskAnuluj);
        add(panelDolny, BorderLayout.SOUTH);
        
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LogowanieUzytkownika::new);
    }
}
