package com.casa.User.caseuserls.model;
import com.casa.User.caseuserls.genCaser.Case;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "CasaConteiner")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CasaConteinerModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 10)
    private Case genero;

    @Column(nullable = false)
    private String tipoDeCasa;



}
