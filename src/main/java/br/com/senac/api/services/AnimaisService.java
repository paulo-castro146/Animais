package br.com.senac.api.services;

import br.com.senac.api.dtos.AnimaisRequestDto;
import br.com.senac.api.entidades.Animais;
import br.com.senac.api.repositorios.AnimaisRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnimaisService {
    @Autowired
    private AnimaisRepositorio animaisRepositorio;

    public List<Animais> listarTodos() {
        return animaisRepositorio.findAll();
    }

    public Animais criar(AnimaisRequestDto produto) {
        Animais animalPersit = this.animaisRequestDtoParaAnimais(produto);

        return animaisRepositorio.save(animalPersit);
    }

    public Animais atualizar(Long id, AnimaisRequestDto produto) {
        if(animaisRepositorio.existsById(id)) {
            Animais animalPersit = this.animaisRequestDtoParaAnimais(produto);
            animalPersit.setId(id);

            return animaisRepositorio.save(animalPersit);
        }

        throw new RuntimeException("Animal não encontrada!");
    }

    public void deletar(Long id) {
        if(animaisRepositorio.existsById(id)) {
            animaisRepositorio.deleteById(id);
            return;
        }

        throw new RuntimeException("Animal não encontrada!");
    }

    public Animais listarPorId(Long id) {
        Optional<Animais> produtoRetorno = animaisRepositorio.findById(id);
        if(produtoRetorno.isPresent()) {
            return produtoRetorno.get();
        }

        throw new RuntimeException("Animal não encontrada!");
    }

    private Animais animaisRequestDtoParaAnimais
            (AnimaisRequestDto entrada) {
        Animais saida = new Animais();
        saida.setNome(entrada.getNome());

        return saida;
    }
}
