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

    public AgregaPesajeACosechadorGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonAceptar);

        ctrlProd = ControladorProduccion.getInstancia();
        cargarCosechadores();
        cargarCalidades();

        buttonAceptar.addActionListener(e -> onOK());
        buttonCancelar.addActionListener(e -> onCancel());

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        contentPane.registerKeyboardAction(
                e -> onCancel(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT
        );

        comboBoxCosechador.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarCuadrillas();
            }
        });
    }

    private void cargarCosechadores() {
        comboBoxCosechador.removeAllItems();
        String[] cosechadoresArr = ctrlProd.listCosechadores();

        Arrays.stream(cosechadoresArr)
                .map(c -> {
                    String[] datos = c.split(";");
                    return datos[0].trim() + "; " + datos[1].trim();
                })
                .forEach(comboBoxCosechador::addItem);

        if (comboBoxCosechador.getItemCount() > 0) {
            cargarCuadrillas();
        }
    }

    private void cargarCuadrillas() {
        comboBoxCuadrilla.removeAllItems();

        if (comboBoxCosechador.getSelectedItem() == null) return;

        String rutStr = comboBoxCosechador.getSelectedItem().toString().split(";")[0].trim();

        try {
            String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(Rut.of(rutStr));
            for (String c : cuadrillas) {
                comboBoxCuadrilla.addItem(c);
            }

            if (comboBoxCuadrilla.getItemCount() == 0) {
                GUIMsg.info("El cosechador no tiene cuadrillas activas");
            }

        } catch (GestionHuertosException e) {
            GUIMsg.error(e.getMessage());
        }
    }

    private void cargarCalidades() {
        comboBoxCalidad.removeAllItems();
        for (Calidad c : Calidad.values()) {
            comboBoxCalidad.addItem(c);
        }
    }

    private void onOK() {
        try {
            if (textFieldIDPesaje.getText().isBlank()
                    || textFieldCantKilos.getText().isBlank()
                    || comboBoxCosechador.getSelectedItem() == null
                    || comboBoxCuadrilla.getSelectedItem() == null
                    || comboBoxCalidad.getSelectedItem() == null) {

                GUIMsg.error("Existen datos incorrectos o faltantes");
                return;
            }

            int idPesaje = Integer.parseInt(textFieldIDPesaje.getText().trim());
            double kilos = Double.parseDouble(textFieldCantKilos.getText().trim());

            if (idPesaje < 0) {
                GUIMsg.error("El ID pesaje no puede ser negativo");
                return;
            }
            if (kilos <= 0) {
                GUIMsg.error("El kilos no puede ser 0 o negativo");
                return;
            }


            String rutStr = comboBoxCosechador.getSelectedItem().toString().split(";")[0].trim();
            Rut rut = Rut.of(rutStr);

            String[] datosCuadrilla = comboBoxCuadrilla.getSelectedItem().toString().split(";");
            int idCuadrilla = Integer.parseInt(datosCuadrilla[0].trim());

            Calidad calidad = (Calidad) comboBoxCalidad.getSelectedItem();


            String[] planes = ctrlProd.listPlanesCosecha();
            String[] cuadrillas = ctrlProd.getCuadrillasDeCosechadorDePlan(rut);

            int idPlan = -1;

            for (String planStr : planes) {
                String[] datosPlan = planStr.split(";");
                if (!datosPlan[6].trim().equals("EJECUTANDO")) continue;

                for (String cuad : cuadrillas) {
                    int idCuad = Integer.parseInt(cuad.split(";")[0].trim());
                    if (idCuad == idCuadrilla) {
                        idPlan = Integer.parseInt(datosPlan[0].trim());
                        break;
                    }
                }
            }

            if (idPlan < 0) {
                GUIMsg.error("No se pudo determinar el plan de cosecha");
                return;
            }


            ctrlProd.addPesaje(idPesaje, rut, idPlan, idCuadrilla, kilos, calidad);
            GUIMsg.info("Pesaje agregado correctamente");

        } catch (NumberFormatException e) {
            GUIMsg.error("Los valores numéricos son incorrectos");
            return;
        } catch (GestionHuertosException e) {
            GUIMsg.error(e.getMessage());
            return;
        }
        dispose();
    }

    private void onCancel() {
        dispose();
    }

    public static void display() {
        AgregaPesajeACosechadorGUI dialog = new AgregaPesajeACosechadorGUI();
        dialog.pack();
        dialog.setVisible(true);
    }

}
