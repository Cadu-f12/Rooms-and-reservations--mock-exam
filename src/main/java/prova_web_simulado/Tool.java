package prova_web_simulado;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Tool {
    public static void main(String[] args) {
        String password = new BCryptPasswordEncoder().encode("senai123");
        System.out.println(password);
    }
}
