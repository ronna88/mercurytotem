package br.com.suxberger.mercury.domain.leitura;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Repository;

import br.com.suxberger.mercury.domain.leitura.Leitura;


@Repository
public interface LeituraRepository extends PagingAndSortingRepository<Leitura, Integer> { 

	List<Leitura> findByPessoaId(@Param("id") Integer id);
	
	List<Leitura> findByDateTime(@Param("data") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime data);
	
	@Query(value = "SELECT * FROM LEITURA WHERE (DATE_TIME BETWEEN :inicio AND :fim) AND PESSOA_ID = :id", nativeQuery = true)
	List<Leitura> findByDates(@Param("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
			@Param("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
			@Param("id") Integer id);
	
	//@Query(value = "SELECT LEITURA.DATA_HORA, LEITURA.TEMPERATURA, PESSOA.NOME FROM LEITURA "     where temperature > 37.3
	//		+ "JOIN PESSOA ON PESSOA.ID = LEITURA.PESSOA_ID WHERE (LEITURA.DATA_HORA BETWEEN :inicio AND :fim)", nativeQuery = true)
	@Query(value = "SELECT * FROM LEITURA JOIN PESSOA ON PESSOA.ID = LEITURA.PESSOA_ID  WHERE (DATE_TIME BETWEEN :inicio AND :fim)", nativeQuery = true)
	List<Leitura> findAllHoje(@Param("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
			@Param("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim);
	
	@Query(value = "SELECT * FROM mercury.leitura where date_time between :inicio and :fim group by pessoa_id", nativeQuery = true)
	List<Leitura> findTotalPessoas(@Param("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
			@Param("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim);
	
	@Query(value = "SELECT * FROM LEITURA JOIN PESSOA ON PESSOA.ID = LEITURA.PESSOA_ID  WHERE ( (DATE_TIME BETWEEN :inicio AND :fim) AND (temperature >= 37.3) )", nativeQuery = true)
	List<Leitura> findAllHojeFever(@Param("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
			@Param("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim);
	
	@Query(value = "SELECT * FROM LEITURA JOIN PESSOA ON PESSOA.ID = LEITURA.PESSOA_ID  WHERE( (DATE_TIME BETWEEN :inicio AND :fim) AND (temperature < 37.3) )" , nativeQuery = true)
	List<Leitura> findAllHojeNormal(@Param("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
			@Param("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim);
}
