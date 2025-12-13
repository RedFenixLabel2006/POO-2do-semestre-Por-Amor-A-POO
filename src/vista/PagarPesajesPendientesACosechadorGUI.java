package vista;

import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import java.awt.event.*;

public class PagarPesajesPendientesACosechadorGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonAceptar;
    private JButton buttonCancelar;
    private JTable table1;
    private JTextField textFieldIDPago;
    private JTextField textFieldRUTCosechador;
    private JLabel textTotalPagar;

    public PagarPesajesPendientesACosechadorGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonAceptar);

        buttonAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() {
        // add your code here
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        PagarPesajesPendientesACosechadorGUI dialog = new PagarPesajesPendientesACosechadorGUI();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
