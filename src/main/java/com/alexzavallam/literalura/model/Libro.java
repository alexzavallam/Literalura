
package com.alexzavallam.literalura.model;

import jakarta.persistence.*;

@Entity
public class Libro {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String titulo;
 private String idioma;
 private Integer descargas;

 @ManyToOne
 private Autor autor;
}
