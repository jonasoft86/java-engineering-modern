package ProgramacionFuncional.Predicate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Predicate;

public class Main {
        public static void main(String[] args) {                
            List<Usuario> usuarios = Arrays.asList(
            new Usuario("Ana", true),
            new Usuario("Pedro", false),
            new Usuario("Juan", true)
            );


        Predicate<Usuario> activo = Usuario::isActivo;

        List<String> activos = usuarios.stream()
                .filter(activo)
                .map(Usuario::getNombre)
                .collect(Collectors.toList());

        System.out.println(activos); // [Ana, Juan]
    }  
}
