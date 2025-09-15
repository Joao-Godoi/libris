package dev.godoi.libris.adapters.in.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserModelResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String cpf;
    private String rg;
    private String address;
    private String phone;
    private String email;
}