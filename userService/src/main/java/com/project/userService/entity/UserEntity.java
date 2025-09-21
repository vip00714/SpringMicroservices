package com.project.userService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table( name = "User Table")

public class UserEntity {

    @Id                                  // This annotation is used for primary key in the table.
    @Column(name = "UserID")
    private Integer userId;

    @Column(name = "User NAME")
    private String userName;

    @Column(name = "RATING")
    private String rating;

    @Column(name = "ABOUT")
    private String about;



}
