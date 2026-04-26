package com.mycompany.sistemaconsultaweb;

import controller.*;
import model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class SistemaConsultaWeb {

    public static void main(String[] args) {
        try {
            // Paciente
            PacienteController pacienteController = new PacienteController();
            PacienteModel paciente = new PacienteModel("Maria", "12345678901", "maria@email.com",
                    "11999999999", "Rua A, 123", "Unimed");
            pacienteController.cadastrarPaciente(paciente);

            // Médico
            MedicoController medicoController = new MedicoController();
            MedicoModel medico = new MedicoModel("Dr. João", "98765432100", "joao@email.com",
                    "11988887777", "Rua B, 456", "CRM1234", "Cardiologia", "Seg,Qua", "08:00-12:00");
            medicoController.cadastrarMedico(medico);

            // Consulta
            ConsultaController consultaController = new ConsultaController();
            ConsultaModel consulta = new ConsultaModel(paciente.getId(), medico.getId(),
                    LocalDate.now(), LocalTime.of(9, 0), "pendente");
            consultaController.agendarConsulta(consulta);

            // Ficha Médica
            FichaMedicaController fichaController = new FichaMedicaController();
            FichaMedicaModel ficha = new FichaMedicaModel(paciente.getId(), medico.getId(),
                    "Paciente apresenta sintomas leves.");
            fichaController.registrarFicha(ficha);

            // Relatório
            RelatorioController relatorioController = new RelatorioController();
            RelatorioModel relatorio = new RelatorioModel(consulta.getId(), "pendente",
                    LocalDate.now(), LocalDate.now().plusDays(7),
                    "Resumo de consultas pendentes");
            relatorioController.gerarRelatorio(relatorio);

            // Impressão dos registros
            List<PacienteModel> pacientes = pacienteController.listarPacientes();
            List<MedicoModel> medicos = medicoController.listarMedicos();
            List<ConsultaModel> consultas = consultaController.listarConsultas();
            List<FichaMedicaModel> fichas = fichaController.listarFichas();
            List<RelatorioModel> relatorios = relatorioController.listarRelatorios();

            System.out.println("Pacientes: " + pacientes.size());
            System.out.println("Médicos: " + medicos.size());
            System.out.println("Consultas: " + consultas.size());
            System.out.println("Fichas Médicas: " + fichas.size());
            System.out.println("Relatórios: " + relatorios.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
