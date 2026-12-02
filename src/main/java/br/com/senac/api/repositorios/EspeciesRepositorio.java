package br.com.senac.api.repositorios;

import br.com.senac.api.entidades.Especies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspeciesRepositorio extends JpaRepository<Especies, Long> {
}
