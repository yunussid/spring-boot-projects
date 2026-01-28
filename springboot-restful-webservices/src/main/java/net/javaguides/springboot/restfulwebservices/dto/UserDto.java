package net.javaguides.springboot.restfulwebservices.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Schema(
        name = "UserDto Model",
        description = "UserDto Model is used to transfer data related to User"
)
public class UserDto {
    @Schema(
            description = "Unique identifier of the User",
            example = "1",
            required = true
    )
    private Long id;

    @Schema(
            description = "First name of the User",
            example = "John",
            required = true
    )
    @NotEmpty(message = "User first name should not be null or empty")
    private String firstName;

    @Schema(
            description = "Last name of the User",
            example = "Doe",
            required = true
    )
    @NotEmpty(message = "Use last name should not be null or empty")
    private String lastName;

    @Schema(
            description = "Email address of the User",
            example = "yunus@gmail.com"
    )
    @NotEmpty(message = "User email should not be null or empty ")
    @Email(message = "Email should be valid")
    private String email;
}
