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
public class Funcionario_CTR extends Pessoa_DAO {
    Funcionario_DAO funcionario_DAO = new Funcionario_DAO();
    public String mostrarDadosFunc(Funcionario_DTO funcionario_DTO){
        return funcionario_DAO.
                mostrarDadosFunc(funcionario_DTO);
    }
}
