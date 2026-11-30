package pe.upc.sobracero.security;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name = "Usuario") // mismo nombre de entidad JPA que antes del cambio de estructura
@Table(name = "usuario")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String correo;
    private String claveHash;

    @Enumerated(EnumType.STRING)
    private Role rol;

    private String nombreMostrado = "";

    @Column(insertable = false, updatable = false)
    private LocalDateTime creadoEn;
}
