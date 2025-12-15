package vista;

import controlador.ControladorProduccion;
import utilidades.Calidad;
import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import java.awt.event.*;
import java.util.Arrays;

public class AgregaPesajeACosechadorGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonAceptar;
    private JButton buttonCancelar;
    private JTextField textFieldIDPesaje;
    private JTextField textFieldCantKilos;
    private JComboBox comboBoxCosechador;
    private JComboBox comboBoxCuadrilla;
    private JComboBox comboBoxCalidad;

    private ControladorProduccion ctrlProd;
    private boolean idValido = false;

    public AgregaPesajeACosechadorGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonAceptar);

        ctrlProd = ControladorProduccion.getInstancia();
        cargarCosechadores();
        cargarCalidades();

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

        // Validar ID cuando se pierde el foco
        textFieldIDPesaje.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
                validarIdPesaje();
            }
        });

        // Actualizar cuadrillas cuando cambia el cosechador
        comboBoxCosechador.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarCuadrillas();
            }
        });
    }

    private void cargarCosechadores() {
        comboBoxCosechador.removeAllItems();
        String[] cosechadoresArr = ctrlProd.listCosechadores();

        String[] listaModificada = Arrays.stream(cosechadoresArr)
                .map(c -> {
                    String[] datos = c.trim().split(";");
                    return datos[0].trim() + "; " + datos[1].trim();
                })
                .toArray(String[]::new);

        Arrays.stream(listaModificada)
                .forEach(comboBoxCosechador::addItem);


        if (comboBoxCosechador.getItemCount() > 0) {
            cargarCuadrillas();
        }
    }

    private void cargarCuadrillas() {
        comboBoxCuadrilla.removeAllItems();
        if (comboBoxCosechador.getSelectedItem() == null) {
            return;
        }
        String rutCosechador = obtenerRutCosechador();
        try {
            String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(Rut.of(rutCosechador));
            for (String cuadrilla : cuadrillas) {
                comboBoxCuadrilla.addItem(cuadrilla);
            }

            if (comboBoxCuadrilla.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "El cosechador seleccionado no tiene cuadrillas activas en planes en ejecución",
                        "Información",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarCalidades() {
        comboBoxCalidad.removeAllItems();
        for (Calidad calidad : Calidad.values()) {
            comboBoxCalidad.addItem(calidad);
        }
    }

    private void validarIdPesaje() {
        String idPesajeStr = textFieldIDPesaje.getText().trim();

        if (idPesajeStr.isEmpty()) {
            idValido = false;
            return;
        }

        int idPesaje;
        try {
            idPesaje = Integer.parseInt(idPesajeStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El ID no es un número válido",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            idValido = false;
            return;
        }

        if (idPesaje < 0) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número positivo",
                    "Error", JOptionPane.ERROR_MESSAGE);
            idValido = false;
            return;
        }

        idValido = true;
    }

    private String obtenerRutCosechador() {
        if (comboBoxCosechador.getSelectedItem() == null) {
            return "";
        }
        String[] datosCosechador = comboBoxCosechador.getSelectedItem().toString().split(";");
        return datosCosechador[0].trim();
    }

    private int obtenerIdCuadrilla() {
        if (comboBoxCuadrilla.getSelectedItem() == null) {
            return -1;
        }

        String[] datosCuadrilla = comboBoxCuadrilla.getSelectedItem().toString().split(";");
        String idCuadrillaStr = datosCuadrilla[0].trim();

        try {
            return Integer.parseInt(idCuadrillaStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El valor de la cuadrilla es incorrecto",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    private int obtenerIdPlanDeCuadrilla() {
        String rutCosechador = obtenerRutCosechador();
        int idCuadrilla = obtenerIdCuadrilla();

        if (idCuadrilla < 0 || rutCosechador.isEmpty()) {
            return -1;
        }

        try {

            String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(Rut.of(rutCosechador));

            String[] planes = ctrlProd.listPlanesCosecha();

            for (String planStr : planes) {
                String[] datosPlan = planStr.trim().split(";");
                int idPlan = Integer.parseInt(datosPlan[0]);
                String estadoPlan = datosPlan[6].trim();


                if (estadoPlan.equals("EJECUTANDO")) {

                    for (String cuad : cuadrillas) {
                        String[] partesCuad = cuad.trim().split(";");
                        int idCuad = Integer.parseInt(partesCuad[0].trim());

                        if (idCuad == idCuadrilla) {
                            return idPlan;
                        }
                    }
                }
            }
        } catch (GestionHuertosException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al determinar el plan de cosecha: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }

        JOptionPane.showMessageDialog(this,
                "No se pudo determinar el plan de cosecha de la cuadrilla",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        return -1;
    }

    private Calidad obtenerCalidad() {
        return (Calidad) comboBoxCalidad.getSelectedItem();
    }

    private double obtenerKilos() {
        String kilosStr = textFieldCantKilos.getText().trim();

        if (kilosStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar la cantidad de kilos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }

        try {
            double kilos = Double.parseDouble(kilosStr);
            if (kilos <= 0) {
                JOptionPane.showMessageDialog(this,
                        "La cantidad de kilos debe ser mayor a 0",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            return kilos;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El valor de los kilos es incorrecto",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    private int obtenerIdPesaje() {
        String idPesajeStr = textFieldIDPesaje.getText().trim();

        if (idPesajeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar un ID de pesaje",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }

        try {
            return Integer.parseInt(idPesajeStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El ID de pesaje debe ser un número",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    private void onOK() {
        // Validar que todos los campos estén completos
        if (comboBoxCosechador.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un cosechador",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (comboBoxCuadrilla.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una cuadrilla",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Rut rut;
        Calidad calidad = obtenerCalidad();
        double kilos = obtenerKilos();
        int idCuadrilla = obtenerIdCuadrilla();
        int idPlan = obtenerIdPlanDeCuadrilla();
        int idPesaje = obtenerIdPesaje();

        if (idCuadrilla < 0 || idPesaje < 0 || idPlan < 0 || kilos < 0) {
            return;
        }

        try {
            rut = Rut.of(obtenerRutCosechador());
        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {

            ctrlProd.addPesaje(idPesaje, rut, idPlan, idCuadrilla, kilos, calidad);
            JOptionPane.showMessageDialog(this,
                    "Pesaje agregado correctamente al cosechador",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCancel() {
        dispose();
    }

    public static void main(String[] args) {
        AgregaPesajeACosechadorGUI dialog = new AgregaPesajeACosechadorGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
}