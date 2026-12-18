package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.service.AdestradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(RestAdestrador.MAPPING)
public class RestAdestrador {

    public static final String MAPPING = "/adestrador";

    @Autowired
    private AdestradorService adestradorService;

    // METODO QUE SALUDA
    @Operation(summary = "Método que saluda")
    @GetMapping("/saludo")
    public String saludo() {
        return "Boas! parece que isto, contra todo pronostico, funciona";
    }

    // CREAR UN NUEVO ADESTRADOR
    @Operation(summary = "Crear un nuevo adestrador")
    @PostMapping
    public Adestrador crearAdestrador(@RequestBody Adestrador adestradorNuevo) {
        return adestradorService.upsert(adestradorNuevo); // Guarda el entrenador utilizando el servicio
    }

    // MOSTRAR TODOS LOS ADESTRADORES
    @Operation(summary = "Obtener todos los adestradores")
    @GetMapping
    public List<Adestrador> obtenerAdestradores() {
        return adestradorService.list(); // Recupera todos los entrenadores registrados
    }

    // BUSCAR ADESTRADOR POR ID
    @Operation(summary = "Obtener adestrador por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Adestrador> obtenerAdestradorPorId(@PathVariable String id) {

        Optional<Adestrador> cajaOpt = adestradorService.getById(id); // Busca el entrenador por su ID

        if (cajaOpt.isPresent()) { // Compruebo si se encontró el entrenador
            return ResponseEntity.ok(cajaOpt.get()); // Devuelve el entrenador encontrado
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si no existe
        }

    }

    // ACTUALIZAR ADESTRADOR
    @Operation(summary = "Actualizar un adestrador")
    @PutMapping("/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id, @RequestBody Adestrador datosNuevos) {

        Optional<Adestrador> cajaOpt = adestradorService.actualizar(id, datosNuevos); // Envía los datos nuevos al servicio para actualizar

        if (cajaOpt.isPresent()) { // Comprueba si se pudo actualizar correctamente
            return ResponseEntity.ok(cajaOpt.get()); // Devuelve el entrenador actualizado
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si el ID no existe
        }

    }

    // ELIMINAR ADESTRADOR POR ID
    @Operation(summary = "Eliminar un adestrador")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAdestrador(@PathVariable String id) {

        boolean borradoExitoso = adestradorService.borrar(id); // Comprueba y elimina el entrenador mediante el servicio

        if (borradoExitoso) {
            return ResponseEntity.noContent().build(); // Devuelve código 204 si se eliminó correctamente
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si el ID no existe
        }

    }

}