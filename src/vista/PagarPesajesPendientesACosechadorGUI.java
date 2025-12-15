package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;

public class PagarPesajesPendientesACosechadorGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonAceptar;
    private JButton buttonCancelar;
    private JTable table1;
    private JTextField textFieldIDPago;
    private JTextField textFieldRUTCosechador;
    private JLabel textTotalPagar;

    private DefaultTableModel modeloTabla;

    public PagarPesajesPendientesACosechadorGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonAceptar);

        // Configurar la tabla
        configurarTabla();

        // Botón Aceptar
        buttonAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        // Botón Cancelar
        buttonCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // Cerrar con X
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // Cerrar con ESC
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);


        textFieldRUTCosechador.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                actualizarTabla();
            }
        });
        textFieldRUTCosechador.addFocusListener(new FocusAdapter() {
        });


        textFieldRUTCosechador.getDocument().addDocumentListener(new DocumentListener() {


            public void insertUpdate(DocumentEvent e) {
                String text = textFieldRUTCosechador.getText();
                String regex ="\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]";

                if (text.matches(regex)) {
                    actualizarTabla();

                }
            }

            public void removeUpdate(DocumentEvent e) {
                actualizarTabla();
            }
            public void changedUpdate(DocumentEvent e) {}

        });
    }


    // PASO 1: Configurar la tabla con sus columnas
    private void configurarTabla() {
        String[] columnas = {"ID", "Fecha", "Tipo", "Kilos", "Precio Kg", "Monto", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        table1.setModel(modeloTabla);
    }

    // PASO 2: Cargar los pesajes impagos en la tabla
    private void actualizarTabla() {
        String rutStr = textFieldRUTCosechador.getText().trim();
        String regex ="\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]";
        if (rutStr.isEmpty() || !rutStr.matches(regex)) {
            modeloTabla.setRowCount(0);
            textTotalPagar.setText("0.0");
            return;
        }

        try {
            modeloTabla.setRowCount(0);

            Rut rutCosechador = Rut.of(rutStr);

            String[] pesajes = ControladorProduccion.getInstancia().listPesajesCosechador(rutCosechador);

            double total = 0;
            for (String pesaje : pesajes) {
                String[] partes = pesaje.split(";");

                if (partes[6].trim().equals("Impago")) {
                    Object[] fila = {
                            partes[0].trim(),  // ID
                            partes[1].trim(),  // Fecha
                            partes[2].trim(),  // Tipo
                            partes[3].trim(),  // Kilos
                            partes[4].trim(),  // Precio Kg
                            partes[5].trim(),  // Monto
                            "impago"           // Estado
                    };
                    modeloTabla.addRow(fila);
                    total += Double.parseDouble(partes[5].trim());
                }
            }
            textTotalPagar.setText(String.format("%.1f", total));


        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            modeloTabla.setRowCount(0);
            textTotalPagar.setText("0.0");
        }
    }

    // PASO 3: Procesar cuando presiona Aceptar
    private void onOK() {
        try {
            String idPagoStr = textFieldIDPago.getText().trim();
            String rutStr = textFieldRUTCosechador.getText().trim();

            if (idPagoStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar el ID del pago", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (rutStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar el RUT del cosechador", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

//            if (modeloTabla.getRowCount() == 0) {
//                JOptionPane.showMessageDialog(this,
//                        "No hay pesajes pendientes para registrar el pago.",
//                        "Información",
//                        JOptionPane.INFORMATION_MESSAGE);
//                return;
//            }


            int idPago = Integer.parseInt(idPagoStr);

            if (idPago < 0 ){
                JOptionPane.showMessageDialog(this, "ID no puede ser negativo", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Rut rutCosechador = Rut.of(rutStr);
            String[] pesjaes = ControladorProduccion.getInstancia().listPesajesCosechador(rutCosechador);
            double monto = 0;
            for (String pesaje : pesjaes) {
                String[] partes = pesaje.split(";");
                monto += Double.parseDouble(partes[5]);
            }
            if (monto > 0)ControladorProduccion.getInstancia().addPagoPesaje(idPago, rutCosechador);


            JOptionPane.showMessageDialog(this,
                    "Pago registrado exitosamente.\nTotal pagado: $ " + String.format("%.1f", monto),
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);


            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (GestionHuertosException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCancel() {
        dispose();
    }

    public static void main(String[] args) {
        PagarPesajesPendientesACosechadorGUI dialog = new PagarPesajesPendientesACosechadorGUI();
        dialog.pack();
        dialog.setVisible(true);
    }
}