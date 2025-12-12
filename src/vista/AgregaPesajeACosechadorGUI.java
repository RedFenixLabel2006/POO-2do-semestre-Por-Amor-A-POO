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
                    String[] datos = c.trim().split(",");
                    return datos[0] + "; " + datos[1];
                })
                .toArray(String[]::new);

        Arrays.stream(listaModificada)
                .forEach(comboBoxCosechador::addItem);

        // Cargar cuadrillas del primer cosechador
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

        // Obtener todos los planes de cosecha
        String[] listPlanes = ctrlProd.listPlanesCosecha();

        // Buscar cuadrillas del cosechador en todos los planes
        for (String planStr : listPlanes) {
            String[] datosPlan = planStr.trim().split(",");
            int idPlan = Integer.parseInt(datosPlan[0]);

            try {
                String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(rutCosechador, idPlan);

                // Agregar cada cuadrilla al combo
                for (String cuadrilla : cuadrillas) {
                    String[] partes = cuadrilla.trim().split(",");
                    String itemCuadrilla = partes[0] + ";" + partes[1];

                    // Verificar que no esté duplicada
                    boolean existe = false;
                    for (int i = 0; i < comboBoxCuadrilla.getItemCount(); i++) {
                        if (comboBoxCuadrilla.getItemAt(i).toString().equals(itemCuadrilla)) {
                            existe = true;
                            break;
                        }
                    }

                    if (!existe) {
                        comboBoxCuadrilla.addItem(itemCuadrilla);
                    }
                }
            } catch (GestionHuertosException e) {
                // Si no hay cuadrillas en este plan, continuar con el siguiente
            }
        }

        if (comboBoxCuadrilla.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "El cosechador seleccionado no tiene cuadrillas asignadas",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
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
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this,
                    "El ID no es un número válido",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            idValido = false;
            return;
        }

        if (idPesaje < 0) {
            JOptionPane.showMessageDialog(this,
                    "El ID debe ser un número positivo",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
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
        // Obtener el ID del plan desde la cuadrilla seleccionada
        int idCuadrilla = obtenerIdCuadrilla();
        String rutCosechador = obtenerRutCosechador();

        if (idCuadrilla < 0) {
            return -1;
        }

        // Buscar en todos los planes cuál contiene esta cuadrilla
        String[] listPlanes = ctrlProd.listPlanesCosecha();

        for (String planStr : listPlanes) {
            String[] datosPlan = planStr.trim().split(",");
            int idPlan = Integer.parseInt(datosPlan[0]);

            try {
                String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(rutCosechador, idPlan);

                for (String cuadrilla : cuadrillas) {
                    String[] partes = cuadrilla.trim().split(",");
                    int idCuad = Integer.parseInt(partes[0]);

                    if (idCuad == idCuadrilla) {
                        return idPlan;
                    }
                }
            } catch (GestionHuertosException e) {
                // Continuar buscando en otros planes
            }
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

    private float obtenerKilos() {
        String kilosStr = textFieldCantKilos.getText().trim();

        if (kilosStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar la cantidad de kilos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return -1;
        }

        try {
            float kilos = Float.parseFloat(kilosStr);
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
        float kilos = obtenerKilos();
        int idCuadrilla = obtenerIdCuadrilla();
        int idPlan = obtenerIdPlanDeCuadrilla();
        int idPesaje = obtenerIdPesaje();

        if (idCuadrilla < 0 || idPesaje < 0 || idPlan < 0 || kilos < 0) {
            // Los mensajes de error ya fueron mostrados en los métodos correspondientes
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

    public static void mostrar() {
        AgregaPesajeACosechadorGUI dialog = new AgregaPesajeACosechadorGUI();
        dialog.pack();
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        mostrar();
    }
}