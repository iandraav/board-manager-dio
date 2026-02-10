package br.com.dio.board_manager.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("COLUMNS")
public class ColumnEntity {
    @Id
    private Long id;
    private String name;
    private int order;
    private Long boardId;

    // Getters e Setters básicos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getBoardId() { return boardId; }
    public void setBoardId(Long boardId) { this.boardId = boardId; }

    public int getOrder() { return order; }
    public void setOrder(int order) { this.order = order; }
}