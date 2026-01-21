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
public class Aluno_DAO extends Pessoa_DAO{
     public String mostraDadosAluno(Aluno_DTO aluno_DTO){
        return "\n O curso do aluno " + aluno_DTO.getCurso() + 
                "\n O prontuario do aluno é: " + aluno_DTO.getProntuario();
    }
    
}
