package cadastro;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author aluno
 */
public class Cliente {
    
    public String cpf;
    public String nome;
    public int idade;
    public String Rg;
    public String dataNascimento;
    
    public static List<Cliente> clientes = new ArrayList();
    
    public void addCliente(Cliente cliente){
        clientes.add (cliente);
    }
    


    public Cliente(){

}
    public Cliente (String cpf, String nome, int idade, String RG, String dataNascimento){
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.Rg = RG;
        this.dataNascimento = dataNascimento;
    }
    
    public String getDados(){
        String dados = "";
        for(int i=0; i < clientes.size(); i++){
            dados += "Cpf: "+clientes.get(i).cpf
                    +"Nome: "+clientes.get(i).nome
                    +"Idade: "+clientes.get(i).idade
                    +"Rg: "+clientes.get(i).Rg
                    +"Data Nascimento: "+clientes.get(i).dataNascimento;
        }
        return dados;
    }
}