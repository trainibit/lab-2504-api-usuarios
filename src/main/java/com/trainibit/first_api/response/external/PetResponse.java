package com.trainibit.first_api.response.external;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PetResponse {
    private int id;
    private CategoryResponse category;
    private String name;
}
