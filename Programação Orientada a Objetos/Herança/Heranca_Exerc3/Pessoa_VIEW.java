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
import javax.swing.JOptionPane;
public class Pessoa_VIEW {
    public static void main(String arg[]){
        
    
        Funcionario_DTO funcionario_DTO = new Funcionario_DTO();
        Funcionario_CTR funcionario_CTR = new Funcionario_CTR();
    
        funcionario_DTO.setNome(JOptionPane.showInputDialog("Informe o nome: "));
        funcionario_DTO.setEndereco(JOptionPane.showInputDialog("Informe o endereco: "));
        funcionario_DTO.setTelefone(JOptionPane.showInputDialog("Informe o telefone: "));
        funcionario_DTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a idade: "))); 
        funcionario_DTO.setSiape(JOptionPane.showInputDialog("Informe o Siape: "));
        funcionario_DTO.setFuncao(JOptionPane.showInputDialog("Informe a função: "));
        
        JOptionPane.showMessageDialog(null, funcionario_CTR.mostrarDadosFunc(funcionario_DTO));
        
        Aluno_DTO aluno_DTO = new Aluno_DTO();
        Aluno_CTR aluno_CTR = new Aluno_CTR();
    
        aluno_DTO.setNome(JOptionPane.showInputDialog("Informe o nome: "));
        aluno_DTO.setEndereco(JOptionPane.showInputDialog("Informe o endereco: "));
        aluno_DTO.setTelefone(JOptionPane.showInputDialog("Informe o telefone: "));
        aluno_DTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a idade: "))); 
        aluno_DTO.setCurso(JOptionPane.showInputDialog("Informe o curso: "));
        aluno_DTO.setProntuario(JOptionPane.showInputDialog("Informe o prontuario: "));
        
        JOptionPane.showMessageDialog(null, aluno_CTR.mostrarDadosAluno(aluno_DTO));
    }
}
