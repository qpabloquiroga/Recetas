package es.uvigo.dagss.recetas;

import es.uvigo.dagss.recetas.daos.*;
import es.uvigo.dagss.recetas.entidades.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Date;

@SpringBootApplication
public class RecetasApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecetasApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(CentroSaludDAO centroDAO, 
                                      MedicoDAO medicoDAO, 
                                      PacienteDAO pacienteDAO, 
                                      AdministradorDAO adminDAO, 
                                      FarmaciaDAO farmaciaDAO,
                                      MedicamentoDAO medicamentoDAO) {
        return args -> {
            // 1. Crear un Centro de Salud (Necesario para Médicos y Pacientes)
            CentroSalud centro = new CentroSalud();
            centro.setNombre("Centro de Salud Central");
            centroDAO.save(centro);

            // 2. Crear Administrador
            adminDAO.save(new Administrador("admin", "1234", "Administrador General", "administrador@example.com"));

            // 3. Crear Médico
            Medico medico = new Medico();
            medico.setLogin("medicouno");
            medico.setPassword("1234");
            medico.setNombre("Michael");
            medico.setApellidos("Jackson");
            medico.setCentroSalud(centro);
            medicoDAO.save(medico);

            // 4. Crear Paciente
            Paciente paciente = new Paciente();
            paciente.setLogin("pacienteuno");
            paciente.setPassword("1234");
            paciente.setNombre("Amaia");
            paciente.setApellidos("Romero");
            paciente.setCentroSalud(centro);
            paciente.setMedico(medico);
            pacienteDAO.save(paciente);

            // 5. Crear Farmacia
            Farmacia farmacia = new Farmacia();
            farmacia.setLogin("farmaciauno");
            farmacia.setPassword("1234");
            farmacia.setNombreEstablecimiento("Farmacia Central");
            farmaciaDAO.save(farmacia);

            // 6. Crear Medicamento
            Medicamento med = new Medicamento();
            med.setNombre("Aspirina 500mg");
            med.setPrincipioActivo("Ácido Acetilsalicílico");
            med.setNumDosis(20);
            medicamentoDAO.save(med);

            System.out.println(">>> Datos de prueba cargados correctamente");
        };
    }
}
