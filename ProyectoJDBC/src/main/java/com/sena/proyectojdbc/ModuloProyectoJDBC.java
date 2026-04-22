package com.sena.proyectojdbc;

import com.sena.dao.UsuarioDAO;
import com.sena.modelo.Usuario;

public class ModuloProyectoJDBC {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        // INSERTAR
        Usuario u = new Usuario("David", "david@mail.com", "1234", "admin");
        dao.insertar(u);

        // LISTAR
        System.out.println("Lista de usuarios:");
        dao.listar().forEach(user ->
                System.out.println(user.getId() + " - " + user.getNombre() + " - " + user.getCorreo())
        );

        // LOGIN
        boolean acceso = dao.login("david@mail.com", "1234");
        System.out.println("Login: " + acceso);

        // ACTUALIZAR (usa un ID que exista, normalmente 1 si es el primero)
        Usuario actualizado = new Usuario("David Actualizado", "david@mail.com", "1234", "admin");
        actualizado.setId(1);
        dao.actualizar(actualizado);

        // LISTAR DESPUÉS DE ACTUALIZAR
        System.out.println("Lista después de actualizar:");
        dao.listar().forEach(user ->
                System.out.println(user.getId() + " - " + user.getNombre() + " - " + user.getCorreo())
        );

        // ELIMINAR (usa un ID existente)
        dao.eliminar(1);

        // LISTAR FINAL
        System.out.println("Lista después de eliminar:");
        dao.listar().forEach(user ->
                System.out.println(user.getId() + " - " + user.getNombre() + " - " + user.getCorreo())
        );
    }
}