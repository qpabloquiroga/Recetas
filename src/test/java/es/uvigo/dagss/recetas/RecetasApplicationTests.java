package es.uvigo.dagss.recetas;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.assertj.core.api.Assertions.assertThat;

import es.uvigo.dagss.recetas.daos.AdministradorDAO;
import es.uvigo.dagss.recetas.entidades.Administrador;
import es.uvigo.dagss.recetas.daos.CitaDAO;
import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.daos.MedicoDAO;
import es.uvigo.dagss.recetas.entidades.Medico;
import es.uvigo.dagss.recetas.daos.PacienteDAO;
import es.uvigo.dagss.recetas.entidades.Paciente;
import es.uvigo.dagss.recetas.entidades.EstadoCita;
import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.daos.RecetaDAO;
import es.uvigo.dagss.recetas.entidades.Medicamento;
import es.uvigo.dagss.recetas.daos.MedicamentoDAO;
import es.uvigo.dagss.recetas.entidades.Farmacia;
import es.uvigo.dagss.recetas.daos.FarmaciaDAO;
import es.uvigo.dagss.recetas.entidades.Prescripcion;
import es.uvigo.dagss.recetas.daos.PrescripcionDAO;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.hamcrest.Matchers.hasSize;

import java.util.Date;

@SpringBootTest
@AutoConfigureMockMvc
class RecetasApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AdministradorDAO administradorDAO;

	@Autowired
	private CitaDAO citaDAO;

	@Autowired
	private MedicoDAO medicoDAO;

	@Autowired
	private PacienteDAO pacienteDAO;

	@Autowired
    private RecetaDAO recetaDAO;

	@Autowired
    private MedicamentoDAO medicamentoDAO;

	@Autowired
	private FarmaciaDAO farmaciaDAO;

	@Autowired
	private PrescripcionDAO prescripcionDAO;

    @Test
    void contextLoads() { }

    // TESTS HU-C1: AUTENTICACIÓN
    @Test
    @Transactional
    void testLoginAdministrador() throws Exception {
        mockMvc.perform(post("/api/usuarios/login")
                .param("login", "admin")
                .param("password", "1234")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("admin"))
                .andExpect(jsonPath("$.nombre").value("Administrador General"));
    }

	@Test
	@Transactional
	void testLoginFallidoContrasenaIncorrecta() throws Exception {
		mockMvc.perform(post("/api/usuarios/login")
				.param("login", "admin")
				.param("password", "passwordIncorrecta"))
				.andExpect(status().isUnauthorized()); 
	}

	@Test
	@Transactional
	void testLoginFallidoLoginNoExistente() throws Exception {
		mockMvc.perform(post("/api/usuarios/login")
				.param("login", "pablo")
				.param("password", "1234"))
				.andExpect(status().isNotFound());
	}

	// TESTS HU-P3: CREACIÓN DE CITA
	@Test
	@Transactional
	void testCrearCitaExitosa() throws Exception {
		Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
		Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();

		String citaJson = "{"
			+ "\"medico\": {\"id\": " + medico.getId() + "},"
			+ "\"paciente\": {\"id\": " + paciente.getId() + "},"
			+ "\"fecha\": \"2026-06-10\","
			+ "\"hora\": \"10:30\","
			+ "\"estado\": \"PLANIFICADA\""
			+ "}";

		mockMvc.perform(post("/api/citas")
				.contentType(MediaType.APPLICATION_JSON)
				.content(citaJson))
				.andExpect(status().isCreated());
	}

    @Test
    @Transactional
    void testCrearCitaFallidaMedicoNoExiste() throws Exception {
        Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();

        String citaJson = "{"
            + "\"medico\": {\"id\": 9999},"
            + "\"paciente\": {\"id\": " + paciente.getId() + "},"
            + "\"fecha\": \"2026-06-10\","
            + "\"hora\": \"10:30\","
            + "\"estado\": \"PLANIFICADA\""
            + "}";

        mockMvc.perform(post("/api/citas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(citaJson))
                .andExpect(status().isNotFound());
    }

	// TESTS HU-M2: VISUALIZACIÓN DE AGENDA
	@Test
    @Transactional
    void testVisualizarAgendaConCitas() throws Exception {
        Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
        Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
        String fechaTest = "2026-05-20";

        Cita cita1 = new Cita();
		cita1.setMedico(medico);
		cita1.setPaciente(paciente);
		cita1.setFecha(java.sql.Date.valueOf(fechaTest));
		cita1.setHora("11:00");

        Cita cita2 = new Cita();
		cita2.setMedico(medico);
		cita2.setPaciente(paciente);
		cita2.setFecha(java.sql.Date.valueOf(fechaTest));
		cita2.setHora("09:00");
        citaDAO.save(cita1);
        citaDAO.save(cita2);

        mockMvc.perform(get("/api/medicos/" + medico.getId() + "/agenda")
                .param("fecha", fechaTest)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].hora").value("09:00"))
                .andExpect(jsonPath("$[1].hora").value("11:00"));
    }

    @Test
    @Transactional
    void testVisualizarAgendaVacia() throws Exception {
        Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
        
        mockMvc.perform(get("/api/medicos/" + medico.getId() + "/agenda")
                .param("fecha", "2028-12-31")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @Transactional
    void testVisualizarAgendaMedicoNoExistente() throws Exception {
        mockMvc.perform(get("/api/medicos/999/agenda")
                .param("fecha", "2026-05-20")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

	// TESTS HU-P2: VISUALIZACIÓN DE CITAS

	@Test
    @Transactional
    void testVisualizarSoloCitasPlanificadas() throws Exception {
        Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
        Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();

        Cita citaPlanificada = new Cita();
		citaPlanificada.setMedico(medico);
		citaPlanificada.setPaciente(paciente);
		citaPlanificada.setFecha(java.sql.Date.valueOf("2026-06-15"));
		citaPlanificada.setHora("10:00");
        
        Cita citaAnulada = new Cita();
		citaAnulada.setMedico(medico);
		citaAnulada.setPaciente(paciente);
		citaAnulada.setFecha(java.sql.Date.valueOf("2026-06-20"));
		citaAnulada.setHora("12:00");
		citaAnulada.setEstado(EstadoCita.ANULADA);
        
        citaDAO.save(citaPlanificada);
        citaDAO.save(citaAnulada);

        mockMvc.perform(get("/api/pacientes/" + paciente.getId() + "/citas")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                // Verificamos que solo hay 1 cita en el JSON (la planificada)
                .andExpect(jsonPath("$", hasSize(1))) 
                .andExpect(jsonPath("$[0].estado").value("PLANIFICADA"))
                .andExpect(jsonPath("$[0].hora").value("10:00"));
    }

    @Test
    @Transactional
    void testPacienteSinCitas() throws Exception {
        Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
        
        mockMvc.perform(get("/api/pacientes/" + paciente.getId() + "/citas")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

	// TESTS HU-M4: CREACIÓN DE PRESCRIPCIONES Y HU-M5: GENERACIÓN DE "PLANES DE
	// RECETA" PARA UNA PRESCRIPCIÓN
	@Test
    @Transactional
    void testCrearPrescripcionYGenerarRecetas() throws Exception {
        Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
        Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
        Medicamento med = medicamentoDAO.findAll().get(0);

        // Definimos un tratamiento de 60 días, 1 dosis al día. 
        // Si la caja tiene 20 dosis, debería generar 3 recetas.
        String prescripcionJson = "{"
                + "\"medico\": {\"id\": " + medico.getId() + "},"
                + "\"paciente\": {\"id\": " + paciente.getId() + "},"
                + "\"medicamento\": {\"id\": " + med.getId() + "},"
                + "\"fechaInicio\": \"2026-02-01\","
                + "\"fechaFin\": \"2026-04-01\"," // 60 días aprox
                + "\"dosisDiaria\": 1,"
                + "\"indicaciones\": \"Tomar después de desayunar\""
                + "}";

        // Creamos la prescripción
        mockMvc.perform(post("/api/prescripciones")
                .contentType(MediaType.APPLICATION_JSON)
                .content(prescripcionJson))
                .andExpect(status().isCreated());

        // Verificar que se han generado las recetas en la BD
        // Buscamos todas las recetas de este paciente
        var recetas = recetaDAO.findAll(); 
        
        // El algoritmo debería haber calculado: 60 días / 20 dosis por caja = 3 cajas/recetas
        assertThat(recetas).hasSize(3);
        
        // Verificar que la primera receta empieza el día de inicio
        assertThat(recetas.get(0).getFechaInicioValidez().toString()).isEqualTo("2026-02-01");
    }

	@Test
	@Transactional
	void testCrearPrescripcionMedicamentoInexistente() throws Exception {
		// Datos válidos de médico y paciente, pero ID de medicamento falso
		Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
		Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
		Long idMedicamentoFalso = 9999L; // Un ID falso

		String prescripcionJson = "{"
				+ "\"medico\": {\"id\": " + medico.getId() + "},"
				+ "\"paciente\": {\"id\": " + paciente.getId() + "},"
				+ "\"medicamento\": {\"id\": " + idMedicamentoFalso + "},"
				+ "\"fechaInicio\": \"2026-02-01\","
				+ "\"fechaFin\": \"2026-04-01\","
				+ "\"dosisDiaria\": 1,"
				+ "\"indicaciones\": \"Este test debe fallar\""
				+ "}";

		// Se intenta crear la prescripción. Se espera un 404 (Not Found)
		mockMvc.perform(post("/api/prescripciones")
				.contentType(MediaType.APPLICATION_JSON)
				.content(prescripcionJson))
				.andExpect(status().isNotFound()); 
	}

	// TESTS HU-P4: VISUALIZACIÓN DE "PLANES DE RECETAS"
	@Test
	@Transactional
	void testVisualizarPlanRecetasSiguiendoArquitectura() throws Exception {
		// El médico crea la prescripción
		Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
		Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
		Medicamento med = medicamentoDAO.findAll().get(0);
		med.setNumDosis(20); 

		String prescripcionJson = "{"
				+ "\"medico\": {\"id\": " + medico.getId() + "},"
				+ "\"paciente\": {\"id\": " + paciente.getId() + "},"
				+ "\"medicamento\": {\"id\": " + med.getId() + "},"
				+ "\"fechaInicio\": \"2026-02-01\","
				+ "\"fechaFin\": \"2026-04-01\","
				+ "\"dosisDiaria\": 1,"
				+ "\"indicaciones\": \"Uso de prueba\""
				+ "}";

		// Creamos la prescripción a través del API
		mockMvc.perform(post("/api/prescripciones")
				.contentType(MediaType.APPLICATION_JSON)
				.content(prescripcionJson))
				.andExpect(status().isCreated());

		// El paciente consulta su plan a través del API
		mockMvc.perform(get("/api/pacientes/" + paciente.getId() + "/recetas")
				.contentType(MediaType.APPLICATION_JSON))
				
		// Se verifican las recetas
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(3))) 
				.andExpect(jsonPath("$[0].estado").value("PLANIFICADA"))
				.andExpect(jsonPath("$[0].fechaInicioValidez").value("2026-02-01"))
				.andExpect(jsonPath("$[2].fechaInicioValidez").value("2026-03-13"));
	}

	// TESTS HU-F2: ANOTACIÓN DE RECETAS "SERVIDA"
	@Test
	@Transactional
	void testServirRecetaPlanificada() throws Exception {
		Farmacia farmacia = farmaciaDAO.findByLogin("farmaciauno").orElseThrow();

		Paciente paciente = pacienteDAO.findByLogin("pacienteuno").orElseThrow();
		Medico medico = medicoDAO.findByLogin("medicouno").orElseThrow();
		Medicamento med = medicamentoDAO.findAll().get(0);
		
		Prescripcion p = new Prescripcion();
		p.setMedico(medico);
		p.setPaciente(paciente);
		p.setMedicamento(med);
		p.setFechaInicio(java.sql.Date.valueOf("2026-01-01"));
		p.setFechaFin(java.sql.Date.valueOf("2026-02-01"));
		p.setDosisDiaria(1.0);
		prescripcionDAO.save(p);
		
		Receta receta = new Receta();
		receta.setPrescripcion(p);

		receta.setFechaInicioValidez(java.sql.Date.valueOf("2026-01-01"));
		receta.setFechaFinValidez(java.sql.Date.valueOf("2026-12-31")); 
		receta.setEstado(EstadoReceta.PLANIFICADA);
		recetaDAO.save(receta);

		// La farmacia sirve la receta enviando sus datos
		String farmaciaJson = "{\"id\": " + farmacia.getId() + ", \"login\": \"farmaciauno\"}";

		mockMvc.perform(patch("/api/recetas/" + receta.getId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(farmaciaJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.estado").value("SERVIDA"));

		// Comprobación en BD
		Receta recetaActualizada = recetaDAO.findById(receta.getId()).get();
		assertThat(recetaActualizada.getEstado()).isEqualTo(EstadoReceta.SERVIDA);
		assertThat(recetaActualizada.getFarmacia().getId()).isEqualTo(farmacia.getId());
	}

	@Test
	@Transactional
	void testServirRecetaYaServidaFalla() throws Exception {
		// Se crea receta ya servida
		Receta receta = new Receta();
		receta.setEstado(EstadoReceta.SERVIDA);
		recetaDAO.save(receta);
		
		Farmacia farmacia = farmaciaDAO.findByLogin("farmaciauno").orElseThrow();
		String farmaciaJson = "{\"id\": " + farmacia.getId() + "}";

		// Se espera 400 Bad Request.
		mockMvc.perform(patch("/api/recetas/" + receta.getId())
				.contentType(MediaType.APPLICATION_JSON)
				.content(farmaciaJson))
				.andExpect(status().isBadRequest());
	}

}