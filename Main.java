//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Joao", "Joao@Joao.com.br");


        UsuarioPrinter printer = new UsuarioPrinter();
        printer.mostrar(usuario);


        UsuarioRepository repository = new UsuarioRepository();
        repository.salvar(usuario);
    }
}


class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
}


class UsuarioPrinter {
    public void mostrar(Usuario usuario) {
        System.out.println("Nome: " + usuario.getNome() + " | Email: " + usuario.getEmail());
    }
}


class UsuarioRepository {
    public void salvar(Usuario usuario) {
        System.out.println("Salvando usuário '" + usuario.getNome() + "' no banco de dados...");
    }
}