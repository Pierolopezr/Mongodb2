package org.example.repository;

import org.example.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PokemonRepository extends MongoRepository<Pokemon, String> {
    // Mrtodo para buscar un Pokémon por su propia ID
    Optional<Pokemon> findById(String id);
    // Metodo personalizado para buscar los Pokémon que pertenecen a un Adestrador específico
    List<Pokemon> findByIdAdestrador(String idAdestrador);
}

