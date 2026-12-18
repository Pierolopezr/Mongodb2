package org.example.service;

import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.model.PokemonAdestradorDTO;
import org.example.repository.AdestradorRepository;
import org.example.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository; // Declaramos la variable del repositorio de Pokémon
    // private final AdestradorRepository adestradorRepository; // para la practica :v
    @Autowired // Inyectamos la dependencia del repositorio a través del constructor
    public PokemonService(PokemonRepository pokemonRepository, AdestradorRepository adestradorRepository) {
        this.pokemonRepository = pokemonRepository;
        // this.adestradorRepository = adestradorRepository; // se quita
    }

    // CREAR O GUARDAR POKEMON
    public Pokemon upsert(Pokemon pokemon) {
        return pokemonRepository.save(pokemon); // Guarda el objeto Pokémon en la base de datos MongoDB
    }

    // MOSTRAR TODOS LOS POKEMONES
    public List<Pokemon> list() {
        return pokemonRepository.findAll(); // Recupera y devuelve todos los Pokémon de MongoDB
    }
    // BUSCAR POKEMON POR ID  - "Aceptando o id dun pokémon devolver info do pokémon usando tan so o repository de Pokémon"
    public Optional<Pokemon> getById(String idBuscado) {
        return pokemonRepository.findById(idBuscado); // Devuelve un Optional con la búsqueda
    }

    // ACTUALIZAR POKEMON
    public Optional<Pokemon> actualizar(String idBuscado, Pokemon datosNuevos) {

        Optional<Pokemon> cajaEncontrada = pokemonRepository.findById(idBuscado); // Busca en MongoDB el registro por ID

        if (cajaEncontrada.isPresent()) { // Comprueba si el Pokémon existe en la base de datos

            Pokemon pokemonExistente = cajaEncontrada.get(); // Extrae la entidad Pokémon contenida en el Optional

            // actualizo cosas de pokeTROLL
            pokemonExistente.setNome(datosNuevos.getNome());
            pokemonExistente.setTipo(datosNuevos.getTipo());
            pokemonExistente.setNivel(datosNuevos.getNivel());
            pokemonExistente.setHabilidades(datosNuevos.getHabilidades());
            pokemonExistente.setIdAdestrador(datosNuevos.getIdAdestrador());

            Pokemon pokemonGuardado = this.upsert(pokemonExistente); // Persiste los cambios llamando a upsert

            return Optional.of(pokemonGuardado); // Devolvemos el Pokémon actualizado envuelto en un Optional

        } else {
            return Optional.empty(); // Devolvemos un Optional vacío indicando fallo en actualización
        }

    }
    // BORRAR POKEMON POR ID
    public boolean borrar(String idBuscado) {

        if (pokemonRepository.existsById(idBuscado)) { // Comprueba si existe la clave en la base de datos

            pokemonRepository.deleteById(idBuscado); // Elimino el Pokémon de MongoDB

            return true; // Retorna true tras borrar con éxito

        } else {
            return false;
        }
    }
    // CREAR SIMULTÁNEAMENTE POKÉMON Y ADESTRADOR MEDIANTE DTO
    public PokemonAdestradorDTO crearPokemonYAdestrador(PokemonAdestradorDTO dtoEntrante) {

        Adestrador entrenadorEnDTO = dtoEntrante.getAdestrador();
       // Adestrador entrenadorGuardado = adestradorRepository.save(dtoEntrante.getAdestrador()); // Guarda el entrenador en MongoDB y genera su ID

        if (entrenadorEnDTO != null && entrenadorEnDTO.getId() != null){
            dtoEntrante.getPokemon().setIdAdestrador(entrenadorEnDTO.getId());
        }

        //dtoEntrante.getPokemon().setIdAdestrador(entrenadorGuardado.getId()); // Enlaza el ID del entrenador dentro del Pokémon

        Pokemon pokemonGuardado = pokemonRepository.save(dtoEntrante.getPokemon()); // Guarda el Pokémon ya enlazado en MongoDB

        return new PokemonAdestradorDTO(pokemonGuardado, entrenadorEnDTO); // Devuelve un DTO con los dos objetos guardados
    }

    // OBTENER ADESTRADOR A PARTIR DEL ID DEL POKÉMON
    public Optional<String> obtenerAdestradorDePokemon(String idPokemon) {

        Optional<Pokemon> cajaPokemon = pokemonRepository.findById(idPokemon); // Busca el Pokémon en MongoDB

        if (cajaPokemon.isPresent() && cajaPokemon.get().getIdAdestrador() != null) { // Comprueba que el Pokémon existe y tiene entrenador asignado

            String idEntrenador = cajaPokemon.get().getIdAdestrador(); // Extrae el ID del entrenador

            return Optional.of(idEntrenador);

            //return adestradorRepository.findById(idEntrenador); // Busca y devuelve al entrenador desde MongoDB

        } else {
            return Optional.empty(); // Devuelve un Optional vacío si no existe el Pokémon o no tiene entrenador
        }

    }
    // OBTENER POKEMON A TRAVES DE LA ID DE UN ADESTRADOR
    public List<Pokemon> obtenerPokemonesDeAdestrador(String idAdestrador) {
        return pokemonRepository.findByIdAdestrador(idAdestrador);
    }
}