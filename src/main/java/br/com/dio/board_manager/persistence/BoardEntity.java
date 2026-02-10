package br.com.dio.board_manager.persistence;

import org.springframework.data.annotation.Id; // Importação necessária
import org.springframework.data.relational.core.mapping.Table;

@Table("BOARDS") // Garante que ele mapeie para a tabela correta
public class BoardEntity {
    
    @Id // Isso resolve o erro!
    private Long id;
    private String name;

    // Getters e Setters (mantenha como estão)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}