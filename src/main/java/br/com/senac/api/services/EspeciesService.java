package br.com.senac.api.services;

import br.com.senac.api.dtos.EspeciesRequestDto;
import br.com.senac.api.entidades.Especies;
import br.com.senac.api.repositorios.EspeciesRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EspeciesService {

    @Autowired
    private EspeciesRepositorio especiesRepositorio;

    public List<Especies> listarTodos() {
        return especiesRepositorio.findAll();
    }

    public Especies criar(EspeciesRequestDto marca) {
        Especies especiePersit = this.especiesRequestDtoDtoParaEspecies(marca);

        return especiesRepositorio.save(especiePersit);
    }

    public Especies atualizar(Long id, EspeciesRequestDto marca) {
        if(especiesRepositorio.existsById(id)) {
            Especies especiePersit = this.especiesRequestDtoDtoParaEspecies(marca);
            especiePersit.setId(id);

            return especiesRepositorio.save(especiePersit);
        }

        throw new RuntimeException("Especie não encontrada!");
    }

    public void deletar(Long id) {
        if(especiesRepositorio.existsById(id)) {
            especiesRepositorio.deleteById(id);
            return;
        }

        throw new RuntimeException("Especie não encontrada!");
    }

    public Especies listarPorId(Long id) {
        Optional<Especies> marcaRetorno = especiesRepositorio.findById(id);
        if(marcaRetorno.isPresent()) {
            return marcaRetorno.get();
        }

        throw new RuntimeException("Especie não encontrada!");
    }

    private Especies especiesRequestDtoDtoParaEspecies
            (EspeciesRequestDto entrada) {
        Especies saida = new Especies();
        saida.setNome(entrada.getNome());

        return saida;
    }
}
