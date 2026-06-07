package az.abb.bookapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@ToString
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="booktable",schema="public")
public class BookEntity {

    @Id
    private Integer id;

    @Column(name = "book_name")
    private String name;


}
