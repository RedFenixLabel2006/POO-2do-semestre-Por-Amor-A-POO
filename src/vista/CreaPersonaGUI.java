package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
       try{
           String rutStr = textFieldRUT.getText();
           String nombre = textFieldNombre.getText();
           String email = textFieldEmail.getText();
           String direccion = textFieldDireccion.getText();
           String datoExtra = textFieldDatoExtra.getText();

           System.out.println("Datos capturados:");
           System.out.println("RUT: " + rutStr);
           System.out.println("Nombre: " + nombre);
           System.out.println("Email: " + email);
           System.out.println("Dirección: " + direccion);
           System.out.println("Dato Extra: " + datoExtra);


           if(rutStr.isBlank() ||nombre.isBlank() ||email.isBlank() ||direccion.isBlank()||datoExtra.isBlank()){
            JOptionPane.showMessageDialog(this,"Uno o mas datos estan ausentes o incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
           }

           System.out.println("Validación de campos vacíos: OK");
           Rut rut = Rut.of(rutStr);

           System.out.println("RUT parseado: OK");

           // Validar selección de tipo
           System.out.println("Propietario selected: " + propietarioRadioButton.isSelected());
           System.out.println("Supervisor selected: " + supervisorRadioButton.isSelected());
           System.out.println("Cosechador selected: " + cosechadorRadioButton.isSelected());

           if (!propietarioRadioButton.isSelected() &&
                   !supervisorRadioButton.isSelected() &&
                   !cosechadorRadioButton.isSelected()) {
               throw new GestionHuertosException("Debe seleccionar un tipo de persona.");
           }


           if(propietarioRadioButton.isSelected()) {

              //direccion comercial
               ControladorProduccion.getInstancia().createPropietario(rut,nombre,email,direccion,datoExtra);
               JOptionPane.showMessageDialog(this, "Propietario creado exitosamente");

               System.out.println("Propietario creado en el controlador");
               dispose();

           }else if(supervisorRadioButton.isSelected()) {

              //profesion
               ControladorProduccion.getInstancia().createSupervisor(rut,nombre,email,direccion,datoExtra);
               JOptionPane.showMessageDialog(this, "Supervisor creado exitosamente");
               dispose();

           }else if(cosechadorRadioButton.isSelected()) {

               //fechaStr
               DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
               LocalDate fechaNacimiento = LocalDate.parse(datoExtra,formatter);
               ControladorProduccion.getInstancia().createCosechador(rut,nombre,email,direccion,fechaNacimiento);
               JOptionPane.showMessageDialog(this, "Cosechador creado exitosamente");
               dispose();
           }
       }catch(GestionHuertosException e){
           JOptionPane.showMessageDialog(this, e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
       }

    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        CreaPersonaGUI dialog = new CreaPersonaGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
}
