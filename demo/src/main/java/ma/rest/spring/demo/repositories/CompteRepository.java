package ma.rest.spring.demo.repositories;

import ma.rest.spring.demo.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // L'annotation @Repository est optionnelle ici mais bonne pratique

/**
 * Le Repository JPA pour l'entité Compte.
 * Hériter de JpaRepository fournit les méthodes CRUD de base.
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
    // Spring Data JPA génère automatiquement l'implémentation de cette interface
    // Les méthodes comme save, findAll, findById, delete sont disponibles
}