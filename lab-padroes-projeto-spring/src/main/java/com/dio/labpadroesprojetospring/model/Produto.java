// lab-padroes-projeto-spring/src/main/java/com/dio/labpadroesprojetospring/model/Produto.java
package com.dio.labpadroesprojetospring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // Import do Lombok
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity // Indica que esta classe é uma entidade JPA
@Data // Gera getters, setters, toString, equals e hashCode do Lombok
@NoArgsConstructor // Construtor sem argumentos do Lombok
@AllArgsConstructor // Construtor com todos os argumentos do Lombok
public class Produto {

    @Id // Indica que 'id' é a chave primária
    @GeneratedValue(strategy = GenerationType.AUTO) // Gera o ID automaticamente
    private Long id;
    private String nome;
    private Double preco; // Usamos Double para o preço

}