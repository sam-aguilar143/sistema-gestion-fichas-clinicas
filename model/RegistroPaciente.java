package model;

public class RegistroPaciente {
  private String CodigoPaciente;
  private String NombrePaciente;
  private int Edad;
  private String Diagnostico;
  private String Fechaingreso;


  
  public RegistroPaciente(String codigoPaciente, String nombrePaciente, int edad, String diagnostico,
        String fechaingreso) {
    CodigoPaciente = codigoPaciente;
    NombrePaciente = nombrePaciente;
    Edad = edad;
    Diagnostico = diagnostico;
    Fechaingreso = fechaingreso;
}
public String getCodigoPaciente() {
    return CodigoPaciente;
}
public void setCodigoPaciente(String codigoPaciente) {
    CodigoPaciente = codigoPaciente;
}
public String getNombrePaciente() {
    return NombrePaciente;
}
public void setNombrePaciente(String nombrePaciente) {
    NombrePaciente = nombrePaciente;
}
public int getEdad() {
    return Edad;
}
public void setEdad(int edad) {
    Edad = edad;
}
public String getDiagnostico() {
    return Diagnostico;
}
public void setDiagnostico(String diagnostico) {
    Diagnostico = diagnostico;
}
public String getFechaingreso() {
    return Fechaingreso;
}
public void setFechaingreso(String fechaingreso) {
    Fechaingreso = fechaingreso;
}
   
}
