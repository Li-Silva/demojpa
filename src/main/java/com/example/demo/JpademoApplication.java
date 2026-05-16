package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.Repository.ICategoriaRepository;
import com.example.demo.model.Categoria;
import java.util.Optional;

@SpringBootApplication
public class JpademoApplication implements CommandLineRunner {

    @Autowired
    private ICategoriaRepository repoCategoria;

    public static void main(String[] args) {
        SpringApplication.run(JpademoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        testConexion();
    }
    
    private void buscarPorId() {
    	Optional<Categoria> optional = repoCategoria.findById(1);
    	if (optional.isPresent()) {
    		Categoria catTemp = new Categoria();
    		catTemp = optional.get();
    		catTemp.setNombre("Caminatas en el volcan");
    		catTemp.setDescripcion("Exigentes caminatas por...");
    		repoCategoria.save(catTemp);
    		System.out.println(optional.get());
    		
    			
    	}else
    		System.out.println("Categoria no encontrada");
    }

    private void testConexion() {

        if(repoCategoria != null) {
            System.out.println("Conexion exitosa" + repoCategoria);
        } else {
            System.out.println("Error de conexion");
        }
    }
}
