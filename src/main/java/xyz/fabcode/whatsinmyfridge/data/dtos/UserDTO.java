package xyz.fabcode.whatsinmyfridge.data.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class UserDTO {
    private String username;
    private String email;
}
