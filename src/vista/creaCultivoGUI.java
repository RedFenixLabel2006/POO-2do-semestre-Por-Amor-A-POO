package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;

import javax.swing.*;
import java.awt.event.*;
import java.util.InputMismatchException;

public class creaCultivoGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JPanel panelIngreso;
    private JTextField IngreID;
    private JTextField IngreEspe;
    private JLabel TituloID;
    private JTextField IngreVari;
    private JTextField IngreRendi;
    private JLabel TituloVariedad;
    private JLabel TituloEspecie;
    private JLabel TituloRendimiento;

    public creaCultivoGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);


        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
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

    private void onOK()  {
        try{
            int numId = Integer.parseInt(IngreID.getText());
            float numRendi = Float.parseFloat(IngreRendi.getText());
            String numVari = IngreVari.getText();
            String numEspecie = IngreEspe.getText();
            if(numId<0 || numRendi<0 || numVari.equals("") || numEspecie.equals("")) {
                JOptionPane.showMessageDialog(this, "Entrada inválida en uno o más datos de entrada", "Error", JOptionPane.ERROR_MESSAGE);
                limpiar();
                return;
            }
            ControladorProduccion.getInstancia().createCultivo(numId,numEspecie,numVari,numRendi);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "El numero no puede ser una letra", "ERROR", JOptionPane.ERROR_MESSAGE );
            limpiar();
            return;
        }
        dispose();
    }

    private void onCancel() {
        dispose();
    }

    public static void display() {
        creaCultivoGUI dialog = new creaCultivoGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
    public void limpiar() {
        IngreID.setText("");
        IngreRendi.setText("");
        IngreVari.setText("");
        IngreEspe.setText("");
    }
}
