package br.com.dio.dto;



import br.com.dio.entity.BoardColumnKindEnum;



public record BoardColumnDTO(Long id,

                             String name,

                             BoardColumnKindEnum kind,

                             int cardsAmount) {

}