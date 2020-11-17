package br.com.suxberger.mercury.domain.pessoa;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;


@Repository
@RepositoryRestResource(exported = false)
public interface PessoaRepository extends PagingAndSortingRepository<Pessoa, Integer> {
	
	Pessoa findByMatricula(String matricula);
	
	@Query(value="SELECT * FROM PESSOA WHERE UPPER(NOME) LIKE %:nome%", nativeQuery = true)
	List<Pessoa> findByNome(@Param("nome") String nome);
	
	Pessoa findByCartao(String cartao);
}
