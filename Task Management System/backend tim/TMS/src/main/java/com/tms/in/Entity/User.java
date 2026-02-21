package com.tms.in.Entity;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user")
public class User {
    @Id
    private Integer userId;
    @Column
    private String username;
    @Column
    private String password;
    @Column
    private String email;
    @Column
    private String fullName;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Project> projects;
    
    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY)
    @JsonIgnore
    private List<UserRoles> userRoles;
    
    @OneToMany(mappedBy="user", cascade=CascadeType.ALL)
    @JsonIgnore
    private List<Notification> notifications;
    
    @OneToMany(mappedBy = "User", cascade = CascadeType.ALL)
    private Set<Task> tasks;


     

}
