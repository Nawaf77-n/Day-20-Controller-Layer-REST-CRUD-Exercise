package com.example.day20contollerlayerrestcrudexercisepart2.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customers {

    private int id;
    private String username;
    private double balance;
}
