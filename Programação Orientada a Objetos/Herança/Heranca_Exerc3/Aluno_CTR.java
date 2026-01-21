/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Heranca_Exerc3;

/**
 *
 * @author nagat
 */
public class Aluno_CTR {
    Aluno_DAO aluno_DAO = new Aluno_DAO();
    public String mostrarDadosAluno(Aluno_DTO aluno_DTO){
        return aluno_DAO.mostraDadosAluno(aluno_DTO);
    }
    
}
