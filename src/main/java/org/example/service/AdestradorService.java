package org.example.service;

import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdestradorService {

    private final AdestradorRepository adestradorRepository;

    @Autowired
    public AdestradorService(AdestradorRepository adestradorRepository) {
        this.adestradorRepository = adestradorRepository;
    }

    // CREAR O GUARDAR ADESTRADOR
    public Adestrador upsert(Adestrador adestrador) {
        return adestradorRepository.save(adestrador); // Guarda el entrenador en MongoDB
    }

    // MOSTRAR TODOS LOS ADESTRADORES
    public List<Adestrador> list() {
        return adestradorRepository.findAll(); // Recupera todos los entrenadores registrados pe causa :v
    }

    // BUSCAR ADESTRADOR POR ID
    public Optional<Adestrador> getById(String idBuscado) {
        return adestradorRepository.findById(idBuscado); // Busca el entrenador por su ID
    }

    // ACTUALIZAR ADESTRADOR
    public Optional<Adestrador> actualizar(String idBuscado, Adestrador datosNuevos) {

        Optional<Adestrador> cajaEncontrada = adestradorRepository.findById(idBuscado); // Busca en MongoDB por ID

        if (cajaEncontrada.isPresent()) { // Comprueba si el entrenador existe

            Adestrador entrenadorExistente = cajaEncontrada.get(); // Extrae el entrenador del Optional

            // ACTUALIZO LOS DATOS DEL ADESTRADOR
            entrenadorExistente.setNome(datosNuevos.getNome());
            entrenadorExistente.setIdade(datosNuevos.getIdade());
            entrenadorExistente.setCidade(datosNuevos.getCidade());

            Adestrador entrenadorGuardado = this.upsert(entrenadorExistente); // Guarda los cambios en MongoDB

            return Optional.of(entrenadorGuardado); // Devuelve el entrenador actualizado

        } else {
            return Optional.empty(); // Devuelve un Optional vacío si no existe el entrenador
        }

    }

    // BORRAR ADESTRADOR POR ID
    public boolean borrar(String idBuscado) {

        if (adestradorRepository.existsById(idBuscado)) { // Comprueba si existe el entrenador en MongoDB

            adestradorRepository.deleteById(idBuscado); // Elimina el entrenador de MongoDB

            return true; // Retorna true tras borrar con éxito

        } else {
            return false;
        }

    }

}