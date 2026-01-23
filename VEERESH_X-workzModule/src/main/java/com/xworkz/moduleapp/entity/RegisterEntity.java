package com.xworkz.moduleapp.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@NamedQueries({
        @NamedQuery(name = "EmailAndPhoneCheck", query = "select r from RegisterEntity r where r.email = :email or r.phone = :phone"),
        @NamedQuery(name = "findByEmail", query = "SELECT s FROM RegisterEntity s WHERE s.email = :email"),
        @NamedQuery(name = "updateCount", query = "update RegisterEntity r set r.loginCount = r.loginCount + 1 where r.email = :eMail"),
        @NamedQuery(name = "getCount", query = "select r.loginCount from RegisterEntity r where r.email = :eMail"),
        @NamedQuery(name = "setCountToZero", query = "update RegisterEntity r set r.loginCount = 0 where r.email = :eMail"),
        @NamedQuery(name = "saveOtp", query = "update RegisterEntity r set r.otp=:otp where r.email=:email"),
        @NamedQuery(name = "verifyOtp", query = "select r from RegisterEntity r where r.email=:email and r.otp=:otp"),
        @NamedQuery(name = "resetPassword", query = "update RegisterEntity r set r.password=:pwd, r.otp=null where r.email=:email")
})
@Entity
@Table(name = "user_Register")
public class RegisterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;

    @Column(name = "age")
    private Integer age;

    @Column(name = "gender")
    private String gender;

    @Column(name = "address")
    private String address;

    @Column(name = "password")
    private String password;

    @Column(name = "login_count")
    private int loginCount;

    @Column(name = "otp")
    private String otp;
}
