import javax.swing.*;

import java.awt.*;
public class KwadratView extends JFrame {

    private JTextField inputField = new JTextField(10);
    private JButton obliczButton = new JButton("Oblicz");

    private JLabel wynikLabel = new JLabel("Wynik: ");


    public KwadratView(){
        super("Kalkulator Kwadratu (MVC)");
        setSize(350, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Liczba:"));
        add(inputField);
        add(obliczButton);
        add(wynikLabel); }


    public String getInput() {
        return inputField.getText();
    }
    public void setWynik(String wynik) {
        wynikLabel.setText("Wynik: " + wynik);}



    public void addObliczListener(java.awt.event.ActionListener listener) {
        obliczButton.addActionListener(listener);

    }

}

