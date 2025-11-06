package br.com.fiap.main;

import br.com.fiap.beans.Lembretes;
import br.com.fiap.dao.LembretesDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteAtualizarLembretes {

    static String texto (String t) {
        return JOptionPane.showInputDialog(t);
    }

    static int inteiro(String i) {
        return Integer.parseInt(JOptionPane.showInputDialog(i));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDAO = new LembretesDAO();

        Lembretes objLembretes = new Lembretes();

        objLembretes.setIdLembretes(inteiro("Informe o ID do lembrete que será atualizado"));
        objLembretes.setMeio(texto("Método de recebimento do lembrete"));
        objLembretes.setMensagem(texto("Mensagem do lembrete"));
        objLembretes.setDataLembrete(texto("Data de receber o lembrete"));

        System.out.println(lembretesDAO.atualizar(objLembretes));
    }



}
