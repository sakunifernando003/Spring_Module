package org.example.back_end.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class JobDTO {
    private Integer id;
    @NotBlank(message = "Job title is mandatory")
    private String jobTitle;
    @NotBlank(message = "Company name is mandatory")
    @Pattern(regexp = "^[a-zA-Z]+$",message = "company name should contain only characters")
    private String company;
    private String location;
    @NotNull(message = "Type is manadatory")
    private String type;
    @Size(min = 10,max = 100,message = "Job description should be at least 10 characters long")
    private String jobDescription;
    private String status;


}
