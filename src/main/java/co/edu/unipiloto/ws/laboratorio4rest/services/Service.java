package co.edu.unipiloto.ws.laboratorio4rest.services;

import co.edu.unipiloto.ws.laboratorio4rest.Person;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Brayan Albornoz
 */


//Clase que expone los servicios REST del laboratorio.
//Aquí se consultan personas, se agrega una nueva persona
@Path("service")
public class Service {

    private static Map<Integer, Person> persons = new HashMap<Integer, Person>();

    static {
        for (int i = 0; i < 10; i++) {
            Person person = new Person();
            int id = i + 1;
            person.setId(id);
            person.setFullName("Persona de prueba " + id);
            person.setAge(new Random().nextInt(40) + 1);
            persons.put(id, person);
        }

        // Persona adicional
        Person nuevaPersona = new Person();
        nuevaPersona.setId(11);
        nuevaPersona.setFullName("Brayan Albornoz");
        nuevaPersona.setAge(22);
        persons.put(11, nuevaPersona);
    }

    
    //Retorna la lista completa de personas en formato JSON.
    @GET
    @Path("personsjson")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Person> getPersonsJson() {
        return new ArrayList<Person>(persons.values());
    }

    
    //Retorna la lista completa de personas en formato XML.
    @GET
    @Path("personsxml")
    @Produces(MediaType.APPLICATION_XML)
    public Persons getPersonsXml() {
        Persons list = new Persons();
        list.setPersons(new ArrayList<Person>(persons.values()));
        return list;
    }

    
    //Retorna una persona por su ID en formato XML.
    @GET
    @Path("personxml/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Person getPersonXml(@PathParam("id") int id) {
        return persons.get(id);
    }

    
    //Retorna una persona por su ID en formato JSON.
    @GET
    @Path("personjson/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Person getPersonJson(@PathParam("id") int id) {
        return persons.get(id);
    }

    
    //Agrega una nueva persona recibida en formato JSON.
    @POST
    @Path("addperson")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Person addPerson(Person person) {
        person.calcularSalario();
        persons.put(person.getId(), person);
        return person;
    }

    
    //Calcula y retorna el salario promedio de todas las personas en XML.
    @GET
    @Path("promediosalarioxml")
    @Produces(MediaType.APPLICATION_XML)
    public SalaryAverage getSalaryAverageXml() {
        double suma = 0;
        int cantidad = persons.size();

        for (Person person : persons.values()) {
            suma += person.getSalario();
        }

        double promedio = 0;
        if (cantidad > 0) {
            promedio = suma / cantidad;
        }

        SalaryAverage average = new SalaryAverage();
        average.setPromedio(promedio);
        return average;
    }

    
    //Calcula y retorna la suma total de salarios en JSON.
    @GET
    @Path("sumasalariosjson")
    @Produces(MediaType.APPLICATION_JSON)
    public SalarySum getSalarySumJson() {
        double suma = 0;

        for (Person person : persons.values()) {
            suma += person.getSalario();
        }

        SalarySum total = new SalarySum();
        total.setSuma(suma);
        return total;
    }

    
    //Clase envoltorio para poder devolver lista de personas en XML.
    @XmlRootElement
    public static class Persons {

        private List<Person> persons;

        
        //Obtiene la lista de personas.
        public List<Person> getPersons() {
            return persons;
        }

        
        //Asigna la lista de personas.
        public void setPersons(List<Person> persons) {
            this.persons = persons;
        }
    }

    
    //Clase envoltorio para devolver el salario promedio en XML.
    @XmlRootElement
    public static class SalaryAverage {

        private double promedio;

        
        //Obtiene el salario promedio.
        public double getPromedio() {
            return promedio;
        }

        
        //Asigna el salario promedio.
        public void setPromedio(double promedio) {
            this.promedio = promedio;
        }
    }

    
    //Clase envoltorio para devolver la suma de salarios en JSON.
    @XmlRootElement
    public static class SalarySum {

        private double suma;

        
        //Obtiene la suma de salarios.
        public double getSuma() {
            return suma;
        }

        
        //Asigna la suma de salarios.
        public void setSuma(double suma) {
            this.suma = suma;
        }
    }
}