package com.nikita.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikita.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>
{
	
}
