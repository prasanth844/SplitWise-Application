package com.maniprasanth.splitwise.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private int id;
    private String name;
    private String email;
    private List<Integer> groupIds;
    private List<Integer> receivingUsers;
    private List<Integer> payingUsers;
}
