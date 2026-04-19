package com.saas.catalogoapi.service;

import com.saas.catalogoapi.dto.CategoriaRequest;
import com.saas.catalogoapi.dto.CategoriaResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Camada de servico que contem a logica de negocio para gerenciar categorias.
 * Os dados sao armazenados em memoria (List) — sem banco de dados.
 *
 * @Service marca esta classe como um bean gerenciado pelo Spring.
 */
@Service
public class CategoriaService {

    // Lista em memoria que simula um banco de dados de categorias
    private final List<CategoriaResponse> categorias = new ArrayList<>();

    // Gerador de IDs sequenciais (thread-safe)
    private final AtomicLong contadorId = new AtomicLong(0);

    /**
     * Construtor que inicializa a lista com 2 categorias de exemplo (Exigência da Aula 05).
     */
    public CategoriaService() {
        categorias.add(new CategoriaResponse(
                contadorId.incrementAndGet(),
                "Eletrônicos",
                "Dispositivos e aparelhos eletrônicos em geral"
        ));
        categorias.add(new CategoriaResponse(
                contadorId.incrementAndGet(),
                "Periféricos",
                "Mouses, teclados, monitores e acessórios"
        ));
    }

    /**
     * Retorna todas as categorias cadastradas.
     */
    public List<CategoriaResponse> listarTodas() {
        return categorias;
    }

    /**
     * Busca uma categoria pelo ID. Lanca excecao se nao encontrar.
     */
    public CategoriaResponse buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada com o ID: " + id));
    }

    /**
     * Cria uma nova categoria a partir dos dados recebidos no request (Record).
     */
    public CategoriaResponse criar(CategoriaRequest request) {
        CategoriaResponse novaCategoria = new CategoriaResponse(
                contadorId.incrementAndGet(),
                request.nome(),
                request.descricao()
        );
        categorias.add(novaCategoria);
        return novaCategoria;
    }
}