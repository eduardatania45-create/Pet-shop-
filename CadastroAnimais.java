
package PetShop;

import java.util.ArrayList;

public class CadastroAnimais {

    private ArrayList<Animal> animais;

    public CadastroAnimais() {
        animais = new ArrayList<>();
    }

    // Cadastrar animal
    public boolean cadastrar(Animal animal) {

        if (buscarPorCodigo(animal.getCodigo()) != null) {
            return false;
        }

        animais.add(animal);
        return true;
    }

    // Listar animais
    public void listarTodos() {

        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }

        for (Animal animal : animais) {
            System.out.println("-------------------------");
            animal.exibirDados();
        }
    }

    // Buscar por código
    public Animal buscarPorCodigo(int codigo) {

        for (Animal animal : animais) {
            if (animal.getCodigo() == codigo) {
                return animal;
            }
        }

        return null;
    }

    // Atualizar animal
    public boolean atualizar(int codigo, String nome,
                             String especie, String raca, int idade) {

        Animal animal = buscarPorCodigo(codigo);

        if (animal == null) {
            return false;
        }

        animal.setNome(nome);
        animal.setEspecie(especie);
        animal.setRaca(raca);
        animal.setIdade(idade);

        return true;
    }

    // Excluir animal
    public boolean excluir(int codigo) {

        Animal animal = buscarPorCodigo(codigo);

        if (animal == null) {
            return false;
        }

        animais.remove(animal);
        return true;
    }

    // Quantidade de animais
    public int quantidadeAnimais() {
        return animais.size();
    }
                }
