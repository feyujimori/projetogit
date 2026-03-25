package Categoria;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String descricao;
    private String livro;

}
