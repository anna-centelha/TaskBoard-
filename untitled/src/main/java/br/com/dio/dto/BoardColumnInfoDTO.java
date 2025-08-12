package br.com.dio.dto;



import br.com.dio.entity.BoardColumnKindEnum;



public record BoardColumnInfoDTO(Long id, int order, BoardColumnKindEnum kind) {

}