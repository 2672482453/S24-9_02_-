package com.tjdz.chapter04.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "viewings")
@TableName("viewings")
public class Viewing implements Serializable {
    @Id
    @TableId(type = IdType.AUTO)
    private Integer id;
    @Column(name = "house_id")
    @TableField("house_id")
    private Integer houseId;
    @Column(name = "tenant_id")
    @TableField("tenant_id")
    private Integer tenantId;
    @Column(name = "view_time")
    @TableField("view_time")
    private LocalDateTime viewTime;
    private String phone;
    private String remark;
    private String status;
    @Column(name = "created_at")
    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField(exist = false)
    private String houseTitle;
    @TableField(exist = false)
    private String tenantName;
}
