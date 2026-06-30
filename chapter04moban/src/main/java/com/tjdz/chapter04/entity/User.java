package com.tjdz.chapter04.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
@TableName("users")
public class User implements Serializable {
    @Id
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String username;
    private String password;
    @Column(name = "real_name")
    @TableField("real_name")
    private String realName;
    private String phone;
    private String email;
    private String role;
    private String avatar;
    private Integer status;
    @Column(name = "created_at")
    @TableField("created_at")
    private LocalDateTime createdAt;
}
