
package PetShop;

import java.util.ArrayList;

public class CadastroTutores {

    private ArrayList<Tutor> tutores;

    public CadastroTutores() {
        tutores = new ArrayList<>();
    }

    // Cadastrar tutor
    public boolean cadastrar(Tutor tutor) {

        if (buscarPorCodigo(tutor.getCodigo()) != null) {
            return false;
        }

        tutores.add(tutor);
        return true;
    }

    // Listar tutores
    public void listarTodos() {

        if (tutores.isEmpty()) {
            System.out.println("Nenhum tutor cadastrado.");
            return;
        }

        for (Tutor tutor : tutores) {
            System.out.println("-------------------------");
            tutor.exibirDados();
        }
    }

    // Buscar tutor por código
    public Tutor buscarPorCodigo(int codigo) {

        for (Tutor tutor : tutores) {
            if (tutor.getCodigo() == codigo) {
                return tutor;
            }
        }

        return null;
    }

    // Atualizar tutor
    public boolean atualizar(int codigo, String nome,
                             String telefone, String email,
                             String endereco) {

        Tutor tutor = buscarPorCodigo(codigo);

        if (tutor == null) {
            return false;
        }

        tutor.setNome(nome);
        tutor.setTelefone(telefone);
        tutor.setEmail(email);
        tutor.setEndereco(endereco);

        return true;
    }

    // Excluir tutor
    public boolean excluir(int codigo) {

        Tutor tutor = buscarPorCodigo(codigo);

        if (tutor == null) {
            return false;
        }

        tutores.remove(tutor);
        return true;
    }

    // Quantidade de tutores
    public int quantidadeTutores() {
        return tutores.size();
    }
}
