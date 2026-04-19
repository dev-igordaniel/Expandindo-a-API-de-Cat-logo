package com.saas.catalogoapi.dto;

/**
 * Record que representa os dados retornados pela API ao consultar uma categoria.
 */
public record CategoriaResponse(Long id, String nome, String descricao) {
}