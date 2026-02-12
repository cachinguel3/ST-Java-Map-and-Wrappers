import Domain.User;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Map<String, User> users = new HashMap<>();
        users.put("joao@joao.com", new User("John", 22));
        users.put("maria@maria.com", new User("Maria", 32));
        users.put("juca@juca.com", new User("Juca", 18));
        users.put("leo@leo.com", new User("Leao", 40));

        System.out.println(users.containsKey("marcos@marcos.com"));
        System.out.println(users.containsValue(new User("Marcos", 40)));


//        System.out.println(users);
//        System.out.println("=====================");
//        users.keySet().forEach(System.out::println);
//        System.out.println("=====================");
//        users.values().forEach(System.out::println);
    }
}
