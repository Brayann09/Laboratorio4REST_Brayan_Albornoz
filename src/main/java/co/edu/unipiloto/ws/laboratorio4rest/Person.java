package co.edu.unipiloto.ws.laboratorio4rest;

import javax.xml.bind.annotation.XmlRootElement;
/**
 *
 * @author Brayan Albornoz
 */
@XmlRootElement
public class Person {

    private int id;
    private String fullName;
    private int age;
    private double salario;

    
    //Constructor vacío requerido para el funcionamiento de Jersey
    public Person() {
    }

    
    //Obtiene el ID de la persona
    public int getId() {
        return id;
    }

    
    //Asigna el ID de la persona
    public void setId(int id) {
        this.id = id;
    }

    
    //Obtiene el nombre completo de la persona
    public String getFullName() {
        return fullName;
    }

    
    //Asigna el nombre completo de la persona
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    
    //Obtiene la edad de la persona
    public int getAge() {
        return age;
    }

    
    //Asigna la edad de la persona y calcula el salario automáticamente
    public void setAge(int age) {
        this.age = age;
        calcularSalario();
    }

    
    //Calcula el salario usando la fórmula del laboratorio
    //salario = edad * salario_minimo / 3
    public void calcularSalario() {
        double salarioMinimo = 1300000;
        this.salario = (age * salarioMinimo) / 3;
    }

    
    //Obtiene el salario calculado
    public double getSalario() {
        return salario;
    }

    
    //Asigna manualmente el salario
    public void setSalario(double salario) {
        this.salario = salario;
    }
}


