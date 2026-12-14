package excelr.assignment._0.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import excelr.assignment._0.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer>{

	Optional<User> findByUserName(String username);

}
