import com.Cliente.Cliente;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        String linha = "";

        List<Cliente> listaDeClientes = new ArrayList<>();


        try (BufferedReader reader = new BufferedReader(new FileReader("clientes.txt"))) {
            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(",");

                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String email = dados[2];

                Cliente cliente = new Cliente(id, nome, email);

                listaDeClientes.add(cliente);

            }

            for (Cliente cliente : listaDeClientes) {
                System.out.println(cliente.gerarXml());
            }

        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}

