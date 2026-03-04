package gui;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import clases.ModeloDeDatos;

public class VentanaLista extends JFrame {
	
	private JTextArea textArea;
    private JScrollPane scrollPane;
    private ModeloDeDatos miModeloDeDatos;

    public VentanaLista(ModeloDeDatos modelo) {

        this.miModeloDeDatos = modelo;

        setTitle("Lista de Estudiantes");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);

        scrollPane = new JScrollPane(textArea);

        add(scrollPane, BorderLayout.CENTER);

        cargarLista();
    }

    private void cargarLista() {
        String lista = miModeloDeDatos.imprimirListaEstudiante();
        textArea.setText(lista);
    }

}
