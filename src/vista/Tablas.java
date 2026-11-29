package vista;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class Tablas {
	public static JTable crear(DefaultTableModel modelo, JPanel panel, int x, int y, int ancho, int alto) {
        JTable tabla = new JTable(modelo);
        tabla.setDefaultEditor(Object.class, null);                    // no se edita a mano
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);   // una fila a la vez
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(x, y, ancho, alto);
        panel.add(scroll);
        return tabla;
    }
}
