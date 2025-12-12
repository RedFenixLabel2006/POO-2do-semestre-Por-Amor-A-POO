package vista;

import controlador.ControladorProduccion;
import utilidades.EstadoPlan;
import utilidades.GestionHuertosException;

import javax.swing.*;
import java.awt.event.*;
import java.util.Arrays;

public class CambiaEstadoPlanGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonAceptar;
    private JButton buttonCancelar;
    private JTextField textFieldIDplan;
    private JComboBox<EstadoPlan> comboBox1;
    private JLabel labelNombre;
    private JLabel labelCumplimiento;
    private JLabel labelEstado;

    public CambiaEstadoPlanGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonAceptar);


        EstadoPlan[] itemsEstadoPlan = EstadoPlan.values();
        comboBox1.setModel(new DefaultComboBoxModel<EstadoPlan>(itemsEstadoPlan));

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
        textFieldIDplan.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                cargarDatosPlan();
            }
        });
    }
    private void cargarDatosPlan(){
        String idPlanStr =textFieldIDplan.getText();
        if (idPlanStr.isEmpty()) {
            limpiarCampos();
            return;
        }
        try{
            int idPlan = Integer.parseInt(idPlanStr);
           String[] planesArr = ControladorProduccion.getInstancia().listPlanesCosecha();

            String planEncontrado = Arrays.stream(planesArr)
                    .filter(planStr -> {
                        String[] datos = planStr.split(";");
                        return Integer.parseInt(datos[0]) == idPlan;
                    })
                    .findFirst()
                    .orElse(null);

            if (planEncontrado == null) {
                limpiarCampos();
                JOptionPane.showMessageDialog(this,
                        "No existe un plan con el ID: " + idPlan,
                        "Plan no encontrado",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            String[] datos = planEncontrado.split(";");
            String nombre = datos[1].trim();
            String estadoActual = datos[6].trim();
            String cumplimientoMeta = datos[10].trim();

            // Mostrar los datos
            labelNombre.setText(nombre);
            labelCumplimiento.setText(cumplimientoMeta + "%");
            labelEstado.setText(estadoActual);

        }catch (NumberFormatException e){
            limpiarCampos();
            JOptionPane.showMessageDialog(this, e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        labelNombre.setText("-");
        labelCumplimiento.setText("-");
        labelEstado.setText("-");
    }
    private void onOK() {
        // add your code here
        String idPlanStr = textFieldIDplan.getText().trim();
        try {

            int idPlan = Integer.parseInt(idPlanStr);
            EstadoPlan nuevoEstado = (EstadoPlan) comboBox1.getSelectedItem();

            if (idPlanStr.isEmpty() || nuevoEstado == null) {
                JOptionPane.showMessageDialog(this,
                        "Uno o mas datos estan ausentes","ERROR",JOptionPane.ERROR_MESSAGE
                );
            }
            ControladorProduccion.getInstancia().changeEstadoPlan(idPlan, nuevoEstado);
            JOptionPane.showMessageDialog(this,
                    "Estado del plan cambiado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);


        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El ID del plan debe ser un número válido",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
            return;
        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        CambiaEstadoPlanGUI dialog = new CambiaEstadoPlanGUI();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
