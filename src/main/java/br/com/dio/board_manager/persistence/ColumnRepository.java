package br.com.dio.board_manager.persistence;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColumnRepository extends CrudRepository<ColumnEntity, Long> { }