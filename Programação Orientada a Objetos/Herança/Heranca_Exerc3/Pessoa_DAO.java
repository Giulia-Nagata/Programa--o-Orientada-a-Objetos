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
public class Pessoa_DAO {
    public String mostraDados(Pessoa_DTO pessoa_DTO){
        return "\n O nome da pessoa é: " + pessoa_DTO.getNome() + 
                "\n O endereço da pessoa é: " + pessoa_DTO.getEndereco() +
                "\n O telefone da pessoa é: " + pessoa_DTO.getTelefone() +
                "\n A idade da pessoa é: " + pessoa_DTO.getIdade();
    }
}
