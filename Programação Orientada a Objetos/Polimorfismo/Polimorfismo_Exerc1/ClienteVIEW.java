/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Polimorfismo_Exerc1;

/**
 *
 * @author nagat
 */
import javax.swing.JOptionPane;

public class ClienteVIEW {
    public static void main(String args[]){
    ClienteDTO clienteDTO = new ClienteDTO();
    ClienteCTR clienteCTR = new ClienteCTR();
    
    clienteDTO.setNome(JOptionPane.showInputDialog("Informe o seu nome"));
    clienteDTO.setRg(JOptionPane.showInputDialog("Informe o RG"));
    clienteDTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a idade")));
    clienteDTO.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Informe a altura")));
    
    JOptionPane.showMessageDialog(null, clienteCTR.mostrarInfo(clienteDTO));
    }
}

