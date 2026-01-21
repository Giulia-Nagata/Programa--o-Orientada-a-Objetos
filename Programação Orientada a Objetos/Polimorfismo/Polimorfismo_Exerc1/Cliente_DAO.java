

package Polimorfismo_Exerc1;


public class Cliente_DAO {
    public String mostrarInfo(ClienteDTO clienteDTO){
        return "O nome informado foi: " + clienteDTO.getNome() +
                "O RG informado foi: " + clienteDTO.getRg() +
                verifica(clienteDTO.getIdade()) +
                verifica(clienteDTO.getAltura());
    }
    
    private String verifica(int idade){
        if(idade > 18){
            return "\n A idade é maior que 18, pode entrar no brinquedo \n";
        } else{
            return "Voce não pode entrar  no brinquedo \n";
        }
    }
    
    private String verifica(double altura){
        if(altura > 1.5){
            return "Altura maior que 1.5, pode entrar no brinquedo \n";
        }else{
            return "Altura menor que 1.5, não pode entra no brinquedo \n";
        }
    }
    
}
