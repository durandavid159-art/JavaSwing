package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import clases.ModeloDeDatos;
import clases.Procesos;
import entidades.Estudiante;

public class VentanaPromedio extends JFrame implements ActionListener {
	
	private JTextField txtMateria;
	private JTextField txtNombre;
	private JTextField txtNota1;
	private JTextField txtNota2;
	private JTextField txtNota3;
	private JButton btnCalcular;
	private JButton btnLimpiar;
	private JLabel lblResultado;
	
	private JButton btnConsultaIndividual;
	private JButton btnLista;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	
	private JButton btnEliminar;
	private JButton btnActualizar;
	
	private JTextField txtDocumento;
	
	private void calcular() {

		try {
		
		Estudiante miEstudiante = new Estudiante();
		
		miEstudiante.setDocumento(txtDocumento.getText());
		miEstudiante.setNombre(txtNombre.getText());
		miEstudiante.setMateria(txtMateria.getText());
		
		miEstudiante.setNota1(Double.parseDouble(txtNota1.getText()));
		miEstudiante.setNota2(Double.parseDouble(txtNota2.getText()));
		miEstudiante.setNota3(Double.parseDouble(txtNota3.getText()));
		
		double promedio = miProceso.calcularPromedio(miEstudiante);
		miEstudiante.setPromedio(promedio);
					
		if (promedio!=-1) {
			lblResultado.setText("Resultado: " + "Hola "+ miEstudiante.getNombre() +", su promedio es: "+promedio);
			lblResultado.setForeground(Color.blue);
			
			if (promedio < 3.5) {
		        lblResultado.setText("Resultado: " + "Hola "+ miEstudiante.getNombre() +", su promedio es: " + promedio + " pierde la materia");
		        lblResultado.setForeground(Color.RED);
			} 
		
			String registro = miModeloDeDatos.registrarEstudiante(miEstudiante);
			
			if(!registro.equals("OK")) {
				JOptionPane.showMessageDialog(null, registro,"ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
			}
		}else {
			lblResultado.setText("Revise los datos, porq no pueden ser negativos ni mayores a 5");
			lblResultado.setForeground(Color.red);
		}
		
		System.out.println("El promedio es: " + promedio);
		
		}catch (NumberFormatException e) {

	        JOptionPane.showMessageDialog(null, 
	            "Las notas deben ser valores numéricos", 
	            "Error", 
	            JOptionPane.ERROR_MESSAGE);
	    }	
	}
	
	
	private void limpiar() {
		txtDocumento.setText("");
		txtNombre.setText("");
		txtMateria.setText("");
		txtNota1.setText("");
		txtNota2.setText("");
		txtNota3.setText("");
		lblResultado.setText("Resultado: ");
		lblResultado.setForeground(Color.black);
	}
	
	private void eliminar() {

	    String documento = txtDocumento.getText();

	    if (documento.equals("")) {
	        JOptionPane.showMessageDialog(null, "Ingrese el nombre del estudiante");
	        return;
	    }

	    String respuesta = miModeloDeDatos.eliminarEstudiante(documento);

	    if (respuesta.equals("OK")) {
	        lblResultado.setText("Estudiante eliminado correctamente");
	        lblResultado.setForeground(Color.BLUE);
	        limpiar();
	    } else {
	        JOptionPane.showMessageDialog(null, respuesta);
	    }
	}
	
	private void actualizar() {

		try {
	    Estudiante estActualizado = new Estudiante();

	    estActualizado.setDocumento(txtDocumento.getText());
	    estActualizado.setNombre(txtNombre.getText());
	    estActualizado.setMateria(txtMateria.getText());
	    estActualizado.setNota1(Double.parseDouble(txtNota1.getText()));
	    estActualizado.setNota2(Double.parseDouble(txtNota2.getText()));
	    estActualizado.setNota3(Double.parseDouble(txtNota3.getText()));

	    double promedio = miProceso.calcularPromedio(estActualizado);

	    if (promedio == -1) {
	        lblResultado.setText("Notas inválidas");
	        lblResultado.setForeground(Color.RED);
	        return;
	    }

	    estActualizado.setPromedio(promedio);

	    String respuesta = miModeloDeDatos.actualizarEstudiante(estActualizado);

	    if (respuesta.equals("OK")) {

	        lblResultado.setText("Estudiante actualizado correctamente. Nuevo promedio: " + promedio);
	        lblResultado.setForeground(Color.BLUE);

	    } else {

	        JOptionPane.showMessageDialog(null, respuesta);
	    }
	    
		}catch (NumberFormatException e) {

	        JOptionPane.showMessageDialog(null,"Las notas deben ser numéricas", "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}
	
	/*
	private void consultarLista() {
		String listaConsultada = miModeloDeDatos.imprimirListaEstudiante();
		textArea.setText(listaConsultada);
	}
	*/
	private void consultaIndividual() {
		String documento = JOptionPane.showInputDialog("Ingrese el documento del estudiante a consultar");
		Estudiante estudianteEncontrado = miModeloDeDatos.consultaEstudiante(documento);
		
		if(estudianteEncontrado!=null) {
			txtDocumento.setText(estudianteEncontrado.getDocumento());
			txtNombre.setText(estudianteEncontrado.getNombre());
			txtMateria.setText(estudianteEncontrado.getMateria());
			txtNota1.setText(estudianteEncontrado.getNota1()+ (""));
			txtNota2.setText(estudianteEncontrado.getNota2()+ (""));
			txtNota3.setText(estudianteEncontrado.getNota3()+ (""));
			lblResultado.setText("El promedio es: " + estudianteEncontrado.getPromedio());	
		}else {
			JOptionPane.showMessageDialog(null, "No se encuenta el estudiante", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
		}
	}
	
	
	
	Procesos miProceso;
	ModeloDeDatos miModeloDeDatos;
	
	public VentanaPromedio() {
		miProceso = new Procesos();
		miModeloDeDatos= new ModeloDeDatos();
		setTitle("Promedio estdudiantes");
		setSize(659, 572);
		setLayout(null);
		getContentPane().setLayout(null);
		setLocationRelativeTo(null);
		
		iniciarComponentes();
	}
	
	private void iniciarComponentes() {
		
		JLabel lblTitulo = new JLabel ("SISTEMA CONTROL NOTAS");
		lblTitulo.setFont(new Font ("verdana", Font.BOLD, 25));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10,26,606,59);
		
		JLabel lblMateria = new JLabel("Materia: ");
		lblMateria.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblMateria.setBounds(348,117,72,22);
		
		txtMateria = new JTextField();
		txtMateria.setBounds(430,120,180,19);
		
		txtNombre = new JTextField();
		txtNombre.setColumns(10);
		txtNombre.setBounds(106,120,201,19);
		
		JLabel lblDocumento = new JLabel("Documento:");
		lblDocumento.setBounds(24, 90, 80, 22);
		
		txtDocumento = new JTextField();
		txtDocumento.setBounds(106, 90, 201, 19);
		
		JLabel lblNombre = new JLabel("Nombre: ");
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNombre.setBounds(24,117,72,22);
		
		txtNota1 = new JTextField();
		txtNota1.setColumns(10);
		txtNota1.setBounds(106,162,96,19);
		
		JLabel lblNota1 = new JLabel("Nota1: ");
		lblNota1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota1.setBounds(24,159,72,22);
		
		txtNota2 = new JTextField();
		txtNota2.setColumns(10);
		txtNota2.setBounds(309,165,96,19);
		
		JLabel lblNota2 = new JLabel("Nota2: ");
		lblNota2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota2.setBounds(227,162,72,22);
		
		txtNota3 = new JTextField();
		txtNota3.setColumns(10);
		txtNota3.setBounds(513,165,96,19);
		
		JLabel lblNota3 = new JLabel("Nota3: ");
		lblNota3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNota3.setBounds(431,162,72,22);
		
		lblResultado = new JLabel("Resultado: ");
		lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblResultado.setBounds(24,215,586,22);
		
		btnCalcular = new JButton("Calcular");
		btnCalcular.setBounds(90,255,112,21);
		btnCalcular.addActionListener(this);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(219,255,112,21);
		btnLimpiar.addActionListener(this);
				
		btnConsultaIndividual = new JButton ("Consultar");
		btnConsultaIndividual.setBounds(348,255, 112,21);
		btnConsultaIndividual.addActionListener(this);
		
		btnLista= new JButton ("Lista");
		btnLista.setBounds(478,255,112,21);
		btnLista.addActionListener(this);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(30,319,586,206);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);		
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(219,285,112,21);
		btnEliminar.addActionListener(this);
		
		btnActualizar = new JButton("Actualizar");
		btnActualizar.setBounds(348,285,112,21);
		btnActualizar.addActionListener(this);
		
		
		add(lblTitulo);
		add(lblMateria);
		add(txtMateria);
		add(btnLimpiar);
		add(btnCalcular);
		add(lblResultado);
		add(lblNota3);
		add(txtNota3);
		add(lblNota2);
		add(txtNota2);
		add(lblNota1);
		add(txtNota1);
		add(lblDocumento);
		add(txtDocumento);		
		add(lblNombre);
		add(txtNombre);	
		
		
		add(btnLista);
		add(scrollPane);
		add(btnLimpiar);
		add(btnConsultaIndividual);
		
		add(btnEliminar);
		add(btnActualizar);
						
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource()==btnCalcular) {
			calcular();
			
			}else if(e.getSource()==btnLimpiar) {
			limpiar();
			
			}else if(e.getSource()==btnConsultaIndividual) {
				consultaIndividual();
				
			}else if(e.getSource()==btnLista) {
				VentanaLista ventanaLista = new VentanaLista(miModeloDeDatos);
			    ventanaLista.setVisible(true);	
			    
			}else if (e.getSource() == btnEliminar) {
			    eliminar();
			    
			}else if (e.getSource() == btnActualizar) {
			    actualizar();
			    
			}
	}	
	
}
