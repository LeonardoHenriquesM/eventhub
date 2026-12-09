package groupe13.esgi.gestionnaireEvenement;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(

				title = "API gestionnaire d'evenements projet SpringBoot",
				version = "1.0",
				description = "API de gestion d'événements avec des commentaires (Grp 13)"

		)
)
public class GestionnaireEvenementsApplication {
	public static void main(String[] args) {

		SpringApplication.run(GestionnaireEvenementsApplication.class, args);

	}
}