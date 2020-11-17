package br.com.suxberger.mercury.domain.user;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppUserRepository extends PagingAndSortingRepository<AppUser, Integer> {

	AppUser findByUsername(String username);
}
