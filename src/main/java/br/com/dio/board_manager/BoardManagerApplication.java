package br.com.dio.board_manager;

import br.com.dio.board_manager.persistence.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BoardManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BoardManagerApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(BoardRepository boardRepo, ColumnRepository colRepo, CardRepository cardRepo) {
        return args -> {
            // 1. Cria o Quadro
            BoardEntity board = new BoardEntity();
            board.setName("Meu Projeto Final DIO");
            board = boardRepo.save(board);

            // 2. Cria uma Coluna ('A Fazer') vinculada ao Quadro
            ColumnEntity column = new ColumnEntity();
            column.setName("A Fazer");
            column.setBoardId(board.getId());
            colRepo.save(column);

            // 3. Cria um Card (Tarefa) vinculado à Coluna
            CardEntity card = new CardEntity();
            card.setTitle("Finalizar Desafio");
            card.setDescription("Entrega do Board Manager concluída com sucesso!");
            card.setColumnId(column.getId());
            cardRepo.save(card);

            System.out.println("✅ DESAFIO CONCLUÍDO: Tudo gravado no MySQL!");
        };
    }
}