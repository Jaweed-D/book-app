package az.abb.bookapi.model.dto;


import lombok.Builder;

@Builder
public record BookDTO(Integer id, String name) {

}
