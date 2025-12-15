package vista;

import controlador.ControladorProduccion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class listaCosechadoresGUI extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JScrollPane JScrollPane;
    private JTable table1;

    private String[] columnas = {"Rut",
            "Nombre",
            "Dirección",
            "Email",
            "Fecha Nac",
            "Nro Cuadrillas",
            "Monto Impago $",
            "Monto Pagado $"

    };

    public listaCosechadoresGUI() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        cargarTablaCosechadores();

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });
    }

    private void onOK() {
        // add your code here
        dispose();
    }

    public static void display() {
        listaCosechadoresGUI dialog = new listaCosechadoresGUI();
        dialog.pack();
        dialog.setVisible(true);
    }

    private void cargarTablaCosechadores() {
        String[] cosechadores = ControladorProduccion.getInstancia().listCosechadores();
        if (cosechadores.length == 0) {
            JOptionPane.showMessageDialog(this, "No se encontro cosechadores registrados", "Informacio", JOptionPane.INFORMATION_MESSAGE);
        } else {
            String[][] datos = Arrays.stream(cosechadores)
                    .map(linea -> linea.split("; "))
                    .toArray(String[][]::new);

            table1.setModel(new DefaultTableModel(datos, columnas));
        }
    }
}
