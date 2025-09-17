import br.com.dio.dao.userDAO;
import br.com.dio.exception.ValidatorException;
import br.com.dio.model.Menu;
import br.com.dio.model.userModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import static br.com.dio.validator.UserValidator.verifyModel;

public class Main {

    private final static userDAO dao=new userDAO();
    private final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            System.out.println("\nBem vindo ao cadastro de usuários, selecione a operação desejada");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Atualizar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Buscar por ID");
            System.out.println("5 - Listar");
            System.out.println("6 - Sair");

            int select= sc.nextInt();
            sc.nextLine(); // Limpa o buffer
            
            var input =Menu.values()[select-1];
            switch (input){
                case SAVE -> {
                    var user=  dao.save(requestToSave() );
                    System.out.println("Usuário cadastrado: "+ user );
                }

                case UPDATE ->{
                    var user=dao.update(requestToUpdate());
                        System.out.println("Usuário atualizado: "+ user);
                }
                case DELETE -> {
                    dao.delete(requestID());
                    System.out.println("Usuário deletado");
                }
                case FIND_BY_ID -> {
                    long id = requestID();
                    var user = dao.findById(id);
                    System.out.println("Usuário com id "+id);
                    System.out.println(user);
                }
                case FIND_ALL -> {
                    var users=dao.findAll();
                    System.out.println("Usuários cadastrados:");
                    users.forEach(System.out::println);

                }
                case EXIT -> System.exit(0);
            }
        }
    }
    private static long requestID(){
        System.out.println("Informe o ID do usuário");
        return sc.nextLong();
    }
        private static userModel requestToSave(){

            System.out.println("Informe o nome do usuário");
            String name = sc.nextLine();
            System.out.println("Informe o email do usuário");
            String email = sc.nextLine();
            System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy)");
            String birthday = sc.nextLine();
            var formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
            var birthdayDate = LocalDate.parse(birthday, formatter);
            userModel model;
            try {
                return validateInPuts(id, name, email, birthday);
            }catch (ValidatorException ex){

            }
            }
    public static userModel validateInputs(final long id, final String name, final String email, final LocalDate birthday) throws ValidatorException {
        var user=new userModel(id, name, email,birthday );
        verifyModel(user);
        return user;
    }
    private static userModel requestToUpdate(){
        System.out.println("Informe o ID do usuário");
        Long id= sc.nextLong();
        sc.nextLine(); // Limpa o buffer
        System.out.println("Informe o nome do usuário");
        String name = sc.nextLine();
        System.out.println("Informe o email do usuário");
        String email = sc.nextLine();
        System.out.println("Informe a data de nascimento do usuário (dd/MM/yyyy)");
        String birthday = sc.nextLine();
        var formatter=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthdayDate = LocalDate.parse(birthday, formatter);
        return validateInPuts(id,name,email,birthday);
    }

}