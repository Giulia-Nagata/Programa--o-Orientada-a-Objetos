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
public class ClienteCTR {
    Cliente_DAO clienteDAO = new Cliente_DAO();
    
    public String mostrarInfo(ClienteDTO clienteDTO){
        return clienteDAO.mostrarInfo(clienteDTO);
    }
    
}
