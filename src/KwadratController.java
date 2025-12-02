

import javax.swing.*;

public class KwadratController {

    private KwadratModel model;

    private KwadratView view;


    public KwadratController(KwadratModel model, KwadratView view) {
        this.model = model;

        this.view = view;


        this.view.addObliczListener(e -> oblicz());
    }

    private void oblicz(){
        try {
            int liczba = Integer.parseInt(view.getInput());
            int wynik = model.obliczKwadrat(liczba);

            view.setWynik(String.valueOf(wynik));
        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(view, "Podaj poprawną liczbę całkowitą!");
        }
    }

}




