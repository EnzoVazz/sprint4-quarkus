package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteSelecionarConsulta {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        ConsultaDAO consultaDAO = new ConsultaDAO();

        List<Consulta> listaConsultas = (ArrayList<Consulta>)consultaDAO.selecionar();

        if (listaConsultas != null){
            for (Consulta a : listaConsultas){
                System.out.println(
                        "-----------------------------\n"+
                        "ID: "+a.getIdConsulta()+"\n"+
                                "Data da consulta: "+a.getData()+"\n"+
                                "Horário da consulta: "+a.getHorario()+"\n"+
                                "Especialista: "+a.getMedico().getEspecialidade()+
                                "\n-----------------------------\n"
                );
            }
        }
    }
}
