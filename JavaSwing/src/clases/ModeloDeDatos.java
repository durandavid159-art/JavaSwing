package clases;

import java.util.HashMap;

import entidades.Estudiante;

public class ModeloDeDatos {
	
	HashMap<String, Estudiante> estudiantesMap;
	
	public ModeloDeDatos() {
		
		estudiantesMap=new HashMap<String, Estudiante>();
	}
	
	public String registrarEstudiante(Estudiante est) {
		
		if (!estudiantesMap.containsKey(est.getDocumento())) {
			estudiantesMap.put(est.getDocumento(), est);
			
			return "Va hacer el registro";
			
		}else {
			
			return "Estudiante existente";
		}
	}
	
	public Estudiante consultaEstudiante(String documento) {
		
		Estudiante estTemporal=null;
		
		if (estudiantesMap.containsKey(documento)) {
			estTemporal=estudiantesMap.get(documento);
		}
		return estTemporal;
	}
	
	public String imprimirListaEstudiante() {
		
		String msj="DATOS ESTUDIANTES\n";
		
		for (Estudiante estudiante : estudiantesMap.values()) {
			msj+= "documento" + estudiante.getDocumento() + "Nombre: "+estudiante.getNombre()+", Materia: " + estudiante.getMateria() +"\n";

			msj+="Nota1: "+estudiante.getNota1() + ", Nota2: "+estudiante.getNota2()+", ";
			msj+="Nota3: "+estudiante.getNota3()+", Promedio:"+estudiante.getPromedio()+"\n \n";
		}
		
		System.out.println(msj);
		
		return msj;
	}
	
	public String eliminarEstudiante(String documento) {

	    if (estudiantesMap.containsKey(documento)) {

	        estudiantesMap.remove(documento);
	        return "OK";

	    } else {
	        return "El estudiante no existe";
	    }
	}
	
	public String actualizarEstudiante(Estudiante estActualizado) {

	    if (estudiantesMap.containsKey(estActualizado.getDocumento())) {

	        estudiantesMap.put(estActualizado.getDocumento(), estActualizado);
	        return "OK";

	    } else {

	        return "El estudiante no existe";
	    }
	}
	
}
