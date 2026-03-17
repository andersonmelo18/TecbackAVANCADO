package br.uniesp.si.techback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends
        JpaRepository<Funcionario,Long> {
}
