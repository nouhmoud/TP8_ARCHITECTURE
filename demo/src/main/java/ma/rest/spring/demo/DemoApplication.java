package ma.rest.spring.demo;

import ma.rest.spring.demo.entities.Compte;
import ma.rest.spring.demo.entities.TypeCompte;
import ma.rest.spring.demo.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class DemoApplication { // Remplacez MsBanqueApplication par le nom de votre classe principale

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// Définition du CommandLineRunner pour l'initialisation des données
	@Bean
	CommandLineRunner start(CompteRepository compteRepository){
		return args -> {
			System.out.println("--- Initialisation des données de test ---");

			// 1. Création de trois comptes avec des soldes aléatoires
			compteRepository.save(new Compte(null, Math.random()*9000 + 1000, new Date(), TypeCompte.EPARGNE));
			compteRepository.save(new Compte(null, Math.random()*9000 + 1000, new Date(), TypeCompte.COURANT));
			compteRepository.save(new Compte(null, Math.random()*9000 + 1000, new Date(), TypeCompte.EPARGNE));

			System.out.println("Comptes créés avec succès.");

			// 2. Affichage des comptes créés pour vérification
			System.out.println("--- Liste des comptes dans la BDD : ---");
			compteRepository.findAll().forEach(c -> {
				System.out.println(c.toString());
			});
			System.out.println("---------------------------------------");
		};
	}
}