package com.collen.timeTrack.dto;

import lombok.*;

@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UserDto {
    private String password;
    private String email;
    private String username;
}
