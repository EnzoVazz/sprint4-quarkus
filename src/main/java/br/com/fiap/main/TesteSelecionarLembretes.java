package br.com.fiap.main;

import br.com.fiap.beans.Lembretes;
import br.com.fiap.dao.LembretesDAO;

import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteSelecionarLembretes {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDAO = new LembretesDAO();

        List<Lembretes> listLembretes = (ArrayList<Lembretes>)lembretesDAO.selecionar();

        if (listLembretes != null){
            for (Lembretes a : listLembretes){
                System.out.println(
                        "-----------------------------\n"+
                                "ID: "+a.getIdLembretes()+"\n"+
                                "Método: "+a.getMeio()+"\n"+
                                "Mensagem: "+a.getMensagem()+"\n"+
                                "Data para receber o lembrete: "+a.getDataLembrete()+"\n"+
                                "\n-----------------------------\n"
                );
            }
        }
    }
}
