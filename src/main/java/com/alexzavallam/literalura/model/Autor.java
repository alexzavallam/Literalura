
package com.alexzavallam.literalura.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Autor {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String nombre;
 private Integer nacimiento;
 private Integer fallecimiento;

 @OneToMany(mappedBy = "autor")
 private List<Libro> libros;

 public Autor(){}
}
