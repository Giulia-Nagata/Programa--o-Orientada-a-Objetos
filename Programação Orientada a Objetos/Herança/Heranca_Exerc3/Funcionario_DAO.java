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
public class Funcionario_DAO extends Pessoa_DAO {
    public String mostrarDadosFunc(Funcionario_DTO funcionario_DTO){
        return mostraDados(funcionario_DTO) + 
                "\n O Siape do funcionario é: " + funcionario_DTO.getSiape() +
                "\n A funçao do fincionario é: " + funcionario_DTO.getFuncao() +
                verificarIdade(funcionario_DTO.getIdade());
    }
    
    private String verificarIdade(int idade){
        String resp = "";
        if(idade < 60){
            int ano_aposentar; 
            ano_aposentar = 60 - idade;
            resp = "\n Falta " + ano_aposentar + " anos para a pessoa se aposentar ";
        }else{
            if(idade >= 60){
                resp = "\n Você já tem idade para se aposentar!! ";
            }
        }
        return resp; 
    }
    
}
