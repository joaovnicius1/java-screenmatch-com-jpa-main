package br.com.joao.screenmatch.DTO;

import br.com.joao.screenmatch.model.Categoria;
import jakarta.persistence.*;

public record SerieDTO(     Long id,
                            String titulo,
                            Integer totalTemporadas,
                            double avaliacao,
                            Categoria genero,
                            String atores,
                            String poster,
                            String sinopse) {

}
