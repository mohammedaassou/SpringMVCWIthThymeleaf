package ma.mundiapolis.thymeleafMohamed.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity // Déclare que cette classe correspond à une table dans la base de données
@NoArgsConstructor // Génère un constructeur sans paramètres
@AllArgsConstructor // Génère un constructeur avec tous les champs
@Getter // Lombok génère tous les getters
@Setter // Lombok génère tous les setters
@ToString // Lombok génère la méthode toString()
@Builder //  créer des objets Product avec un pattern builder
public class Product {

    @Id // Indique que ce champ est la clé primaire
    @GeneratedValue(strategy= GenerationType.IDENTITY) // L'id est généré automatiquement par la BD (auto-incrément)
    private Long id ;

    @NotEmpty
    @Size(min=3, max=50)
    private String name;

    @Min(0)
    private double price;

    @Min(1)
    private double quantity;

}
