package com.example.demo;

import java.util.Optional;
import java.util.List;
import java.util.LinkedList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.example.demo.Repository.ICategoriaRepository;
import com.example.demo.model.Categoria;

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

        guardar();

        guardarTodas();

        buscarTodos();

        buscarTodosOrdenados();

        buscarTodoEnPaginacion();

        buscarPorId();

        encontrarPorIds();

        cantidadCategoria();

        existeId();

        eliminarPorId();

        eliminarTodo();

        borrarEnBatch();
    }

    // GUARDAR UNA CATEGORIA
    private void guardar() {

        Categoria categoria = new Categoria();

        categoria.setNombre("Trips en la playa");
        categoria.setDescripcion("Todo tipo de paseos en la playa");

        repoCategoria.save(categoria);

        System.out.println("Categoria guardada");
    }

    // GUARDAR TODAS LAS CATEGORIAS
    private void guardarTodas() {

        List<Categoria> lista = getCategoria();

        repoCategoria.saveAll(lista);

        System.out.println("Todas las categorias fueron guardadas");
    }

    // BUSCAR Y ACTUALIZAR POR ID
    private void buscarPorId() {

        Optional<Categoria> optional = repoCategoria.findById(1);

        if (optional.isPresent()) {

            Categoria catTemp = optional.get();

            catTemp.setNombre("Caminatas en el volcan");
            catTemp.setDescripcion("Exigentes caminatas por volcanes");

            repoCategoria.save(catTemp);

            System.out.println(catTemp);

        } else {

            System.out.println("Categoria no encontrada");
        }
    }

    // BUSCAR TODAS LAS CATEGORIAS ORDENADAS
    private void buscarTodosOrdenados() {

        List<Categoria> lista = repoCategoria.findAll(Sort.by("nombre"));

        for (Categoria cat : lista) {

            System.out.println(cat.getId() + " " + cat.getNombre());
        }
    }

    // BUSCAR CON PAGINACION
    private void buscarTodoEnPaginacion() {

        Page<Categoria> page = repoCategoria.findAll(PageRequest.of(0, 5));

        System.out.println("Total Categorias: " + page.getTotalElements());

        for (Categoria cat : page) {

            System.out.println(cat.getId() + " " + cat.getNombre());
        }
    }

    // ELIMINAR POR ID
    private void eliminarPorId() {

        repoCategoria.deleteById(1);

        System.out.println("Categoria eliminada");
    }

    // CONTAR CATEGORIAS
    private void cantidadCategoria() {

        long cantidad = repoCategoria.count();

        System.out.println("Cantidad de categorias: " + cantidad);
    }

    // BUSCAR TODAS LAS CATEGORIAS
    private void buscarTodos() {

        Iterable<Categoria> categoria = repoCategoria.findAll();

        for (Categoria cat : categoria) {

            System.out.println(cat.getNombre() + " " + cat.getDescripcion());
        }
    }

    // ELIMINAR TODAS LAS CATEGORIAS
    private void eliminarTodo() {

        repoCategoria.deleteAll();

        System.out.println("Todas las categorias fueron eliminadas");
    }

    // BORRAR EN BATCH
    private void borrarEnBatch() {

        repoCategoria.deleteAllInBatch();

        System.out.println("Categorias eliminadas en batch");
    }

    // VERIFICAR SI EXISTE ID
    private void existeId() {

        boolean existe = repoCategoria.existsById(4);

        System.out.println("La categoria existe: " + existe);
    }

    // ENCONTRAR VARIOS IDS
    private void encontrarPorIds() {

        List<Integer> ids = new LinkedList<Integer>();

        ids.add(1);
        ids.add(3);
        ids.add(6);

        Iterable<Categoria> categoria = repoCategoria.findAllById(ids);

        for (Categoria cat : categoria) {

            System.out.println(cat.getNombre() + " " + cat.getDescripcion());
        }
    }

    // CREAR LISTA DE CATEGORIAS
    private List<Categoria> getCategoria() {

        List<Categoria> lista = new LinkedList<Categoria>();

        Categoria cat1 = new Categoria();
        cat1.setNombre("Trip en la playa");
        cat1.setDescripcion("Paseos en la playa...");

        Categoria cat2 = new Categoria();
        cat2.setNombre("Trip en la ciudad");
        cat2.setDescripcion("Paseos en la ciudad...");

        lista.add(cat1);
        lista.add(cat2);

        return lista;
    }

    // PROBAR CONEXION
    private void testConexion() {

        if (repoCategoria != null) {

            System.out.println("Conexion exitosa " + repoCategoria);

        } else {

            System.out.println("Error de conexion");
        }
    }
}