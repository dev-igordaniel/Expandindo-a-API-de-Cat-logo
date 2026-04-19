package com.saas.catalogoapi.dto;

/**
 * Record que representa os dados recebidos para criar uma nova categoria.
 */
public record CategoriaRequest(String nome, String descricao) {
}