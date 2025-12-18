package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public class CreaPersonaGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonAceptar;
    private JButton buttonCancelar;
    private JTextField textFieldRUT;
    private JTextField textFieldNombre;
    private JTextField textFieldEmail;
    private JTextField textFieldDatoExtra;
    private JRadioButton propietarioRadioButton;
    private JRadioButton cosechadorRadioButton;
    private JRadioButton supervisorRadioButton;
    private JTextField textFieldDireccion;
    private JLabel textoDatoTipo;

    public CreaPersonaGUI() {
        setContentPane(contentPane);
        setModal(true);
        setAlwaysOnTop(true);
        setLocationRelativeTo(null);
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
        propietarioRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textoDatoTipo.setText("Dirección Comercial:");
            }
        });
        cosechadorRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textoDatoTipo.setText("Fecha de nacimiento:");
            }
        });
        supervisorRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textoDatoTipo.setText("Profesión:");
            }
        });
    }

    private void onOK() {
        // add your code here
        setAlwaysOnTop(false);
       try{
           String rutStr = textFieldRUT.getText();
           String nombre = textFieldNombre.getText();
           String email = textFieldEmail.getText();
           String direccion = textFieldDireccion.getText();
           String datoExtra = textFieldDatoExtra.getText();


           if(rutStr.isBlank() ||nombre.isBlank() ||email.isBlank() ||direccion.isBlank()||datoExtra.isBlank()){
               GUIMsg.error("Existen datos incorrectos o faltantes");
               return;
           }

           Rut rut = Rut.of(rutStr);

           if (!propietarioRadioButton.isSelected() &&
                   !supervisorRadioButton.isSelected() &&
                   !cosechadorRadioButton.isSelected()) {

               GUIMsg.error("Debe seleccionar un tipo de persona");
               return;
           }

           if(propietarioRadioButton.isSelected()) {

              //direccion comercial
               ControladorProduccion.getInstancia().createPropietario(rut,nombre,email,direccion,datoExtra);
               GUIMsg.info("Propietario creado exitosamente");

           }else if(supervisorRadioButton.isSelected()) {
              //profesion
               ControladorProduccion.getInstancia().createSupervisor(rut,nombre,email,direccion,datoExtra);
               GUIMsg.info("Supervisor creado exitosamente");

           }else if(cosechadorRadioButton.isSelected()) {
               //fecha
               DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy G", Locale.US)
                       .withResolverStyle(ResolverStyle.STRICT);
               LocalDate fechaNacimiento = LocalDate.parse(datoExtra + " AD",formatter);
               ControladorProduccion.getInstancia().createCosechador(rut,nombre,email,direccion,fechaNacimiento);
               GUIMsg.info("Cosechador creado exitosamente");
           }
       }catch(GestionHuertosException e){
           GUIMsg.error(e.getMessage());
           return;
       }catch (DateTimeParseException e){
           GUIMsg.error("Fecha de nacimiento no valida");
           return;
       }
        dispose();

    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void display() {
        CreaPersonaGUI dialog = new CreaPersonaGUI();
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);

    }
}
