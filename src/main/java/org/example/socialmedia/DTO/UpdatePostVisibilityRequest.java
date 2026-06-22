package org.example.socialmedia.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.socialmedia.Model.Visibility;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePostVisibilityRequest {

    @NotNull(message = "Visibility must not be null")
    private Visibility visibility;
}
