package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.model.PokemonAdestradorDTO;
import org.example.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(RestPokemon.MAPPING)
public class RestPokemon {

    public static final String MAPPING = "/pokemon";

    @Autowired
    private PokemonService pokemonService;

    // METODO QUE SALUDA
    @Operation(summary = "Método que saluda")
    @GetMapping("/saludo")
    public String saludo() {
        return "Boas! parece que isto, contra todo pronóstico, funciona";
    }

    // CREAR UN NUEVO POKEMON
    @Operation(summary = "Crear un nuevo pokemon")
    @PostMapping
    public Pokemon crearPokemon(@RequestBody Pokemon pokemonNuevo) {
        return pokemonService.upsert(pokemonNuevo); // Guarda el Pokémon utilizando el servicio
    }

    // MOSTRAR TODOS LOS POKEMONES
    @Operation(summary = "Obtener todos los pokemones")
    @GetMapping
    public List<Pokemon> obtenerPokemones() {
        return pokemonService.list(); // Recupera todos los Pokémon registrados
    }

    // BUSCAR POKEMON POR ID -
    @Operation(summary = "Obtener pokemon por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> obtenerPokemonPorId(@PathVariable String id) {

        Optional<Pokemon> cajaOpt = pokemonService.getById(id); // Busca el Pokémon por su ID

        if (cajaOpt.isPresent()) { // Comprueba si se encontró el Pokémon
            return ResponseEntity.ok(cajaOpt.get()); // Devuelve el Pokémon encontrado
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si no existe
        }

    }

    // ACTUALIZAR POKEMON
    @Operation(summary = "Actualizar un pokemon")
    @PutMapping("/{id}")
    public ResponseEntity<Pokemon> actualizarPokemon(@PathVariable String id, @RequestBody Pokemon datosNuevos) {

        Optional<Pokemon> cajaOpt = pokemonService.actualizar(id, datosNuevos); // Envía los datos nuevos al servicio para actualizar

        if (cajaOpt.isPresent()) { // Comprueba si se pudo actualizar correctamente
            return ResponseEntity.ok(cajaOpt.get()); // Devuelve el Pokémon actualizado
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si el ID no existe
        }

    }

    // ELIMINAR POKEMON POR ID
    @Operation(summary = "Eliminar un pokemon")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPokemon(@PathVariable String id) { // VOID porque devuele un objeto vacío , solo el numero de estado http

        boolean borradoExitoso = pokemonService.borrar(id); // Comprueba y elimina el Pokémon mediante el servicio

        if (borradoExitoso) {
            return ResponseEntity.noContent().build(); // Devuelve código 204 si se eliminó correctamente
        } else {
            return ResponseEntity.notFound().build(); // Devuelve error 404 si el ID no existe
        }

    }

    // CREAR SIMULTÁNEAMENTE POKÉMON Y ADESTRADOR MEDIANTE DTO
    @Operation(summary = "Crear simultáneamente Pokémon e Adestrador (DTO)")
    @PostMapping("/completo")
    public ResponseEntity<PokemonAdestradorDTO> crearPokemonYAdestrador(@RequestBody PokemonAdestradorDTO dtoEntrante) {

        PokemonAdestradorDTO guardado = pokemonService.crearPokemonYAdestrador(dtoEntrante); // Delega la creación de ambos objetos al servicio

        return ResponseEntity.ok(guardado); // Devuelve HTTP 200 OK con el DTO guardado
    }

    //  OBTENER INFO DEL ADESTRADOR A PARTIR DEL ID DEL POKÉMON
    @Operation(summary = "Obtener información del Adestrador a partir del ID del Pokémon")
    @GetMapping("/{id}/adestrador")
    //public ResponseEntity<Adestrador> obtenerAdestradorDePokemon(@PathVariable String id) {
    public ResponseEntity<String> obtenerAdestradorDePokemon(@PathVariable("id") String idPokemon) {

        Optional<String> cajaOpt = pokemonService.obtenerAdestradorDePokemon(idPokemon); // Busca el entrenador asociado al Pokémon

        if (cajaOpt.isPresent()) { // Comprueba si se encontró al entrenador

            return ResponseEntity.ok(cajaOpt.get()); // Devuelve HTTP 200 OK con los datos del entrenador

        } else {
            return ResponseEntity.notFound().build(); // Devuelve HTTP 404 si no existe el Pokémon o no tiene entrenador
        }

    }


    // OBTENER LOS POKÉMONES DE UN ADESTRADOR
    @GetMapping("/adestrador/{idAdestrador}")
    public ResponseEntity<List<Pokemon>> obtenerPokemonesDeAdestrador(@PathVariable("idAdestrador") String idAdestrador) {

        List<Pokemon> listaPokemones = pokemonService.obtenerPokemonesDeAdestrador(idAdestrador); // Busca los Pokémon asociados al entrenador

        return ResponseEntity.ok(listaPokemones); // Devuelve HTTP 200 OK con la lista de Pokémon
    }

}