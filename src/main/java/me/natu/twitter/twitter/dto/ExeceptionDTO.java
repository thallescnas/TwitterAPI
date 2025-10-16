package me.natu.twitter.twitter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ExeceptionDTO {

    private LocalDateTime timestamp = LocalDateTime.now();
    private String message;
    private int status;
    private String error;

}
