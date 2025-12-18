package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;

import javax.swing.*;
import java.awt.event.*;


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
        setLocationRelativeTo(null);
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
        setAlwaysOnTop(false);
        try{
            String numIdStr = IngreID.getText();
            String numRendiStr = IngreRendi.getText();
            String numVari = IngreVari.getText();
            String numEspecie = IngreEspe.getText();

           if(numIdStr.isBlank() || numRendiStr.isBlank() || numVari.isBlank() || numEspecie.isBlank()){
               GUIMsg.error("Existen datos incorrectos o faltantes");
               limpiar();
               return;
           }
           int numId = Integer.parseInt(numIdStr);
           float numRendi = Float.parseFloat(numRendiStr);

           if(numId<0){
               GUIMsg.error("El ID no puede ser negativo");
               IngreID.setText("");
               return;
           }
           if(numRendi<0){
               GUIMsg.error("El Rendimiento no puede ser negativo");
               IngreRendi.setText("");
               return;
           }

            ControladorProduccion.getInstancia().createCultivo(numId,numEspecie,numVari,numRendi);
           GUIMsg.info("Cultivo creado exitosamente");

        }catch(NumberFormatException e){
            GUIMsg.error("El dato debe ser un número");
            limpiar();
            return;
        } catch (GestionHuertosException e) {
            GUIMsg.error(e.getMessage());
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
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    public void limpiar() {
        IngreID.setText("");
        IngreRendi.setText("");
        IngreVari.setText("");
        IngreEspe.setText("");
    }

    public static void main(String[] args) {
        display();
    }
}
