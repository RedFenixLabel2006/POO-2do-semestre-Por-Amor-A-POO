package vista;

import controlador.ControladorProduccion;
import utilidades.GestionHuertosException;
import utilidades.Rut;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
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

        configurarTabla();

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

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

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


    private void configurarTabla() {
        String[] columnas = {"ID", "Fecha", "Tipo", "Kilos", "Precio Kg", "Monto", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        table1.setModel(modeloTabla);
    }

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

                }
            }
            double total = calcularMontoTotal();
            textTotalPagar.setText(String.format("%.1f", total));


        } catch (GestionHuertosException e) {
            modeloTabla.setRowCount(0);
            textTotalPagar.setText("0.0");

        }
    }


    private void onOK() {
        setAlwaysOnTop(false);
        try {
            String idPagoStr = textFieldIDPago.getText().trim();
            String rutStr = textFieldRUTCosechador.getText().trim();

            if (idPagoStr.isBlank()) {
                GUIMsg.error("Debe ingresar el ID del pago");
                return;
            }

            if (rutStr.isBlank()) {
                GUIMsg.error("Debe ingresar el RUT del cosechador");
                return;
            }


            String regex = "\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]";
            if (!rutStr.matches(regex)) {
                GUIMsg.error("Formato de RUT inválido");
                return;
            }

            Rut rutCosechador = Rut.of(rutStr);

            String[] cosechadores = ControladorProduccion.getInstancia().listCosechadores();
            boolean cosechadorExiste = Arrays.stream(cosechadores)
                    .anyMatch(c -> c.startsWith(rutStr));

            if (!cosechadorExiste) {
                GUIMsg.error("No existe un cosechador registrado con el RUT ingresado");
                return;
            }

            if (modeloTabla.getRowCount() == 0) {
                GUIMsg.error("No hay pesajes pendientes para este cosechador");
                return;
            }

            int idPago = Integer.parseInt(idPagoStr);

            if (idPago < 0) {
                GUIMsg.error("El ID del pago no puede ser negativo");
                return;
            }

            double total = calcularMontoTotal();
            ControladorProduccion.getInstancia().addPagoPesaje(idPago, rutCosechador);

            GUIMsg.info("Pago registrado exitosamente.\nTotal pagado: $ " + String.format("%.1f", total));

        } catch (NumberFormatException e) {
            GUIMsg.error("El ID debe ser un número");
            return;
        } catch (GestionHuertosException e) {
            GUIMsg.error(e.getMessage());
            return;
        }
        dispose();
    }

    private double calcularMontoTotal() {
        double total = 0;
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            total += Double.parseDouble(
                    modeloTabla.getValueAt(i, 5).toString()
            );
        }
        return total;
    }

    private void onCancel() {
        dispose();
    }

    public static void display() {
        PagarPesajesPendientesACosechadorGUI dialog = new PagarPesajesPendientesACosechadorGUI();
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }



}