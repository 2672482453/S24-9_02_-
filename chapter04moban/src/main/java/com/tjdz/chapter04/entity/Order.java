package com.tjdz.chapter04.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "orders")
@TableName("orders")
public class Order implements Serializable {
    @Id
    @TableId(type = IdType.AUTO)
    private Integer id;
    @Column(name = "order_no")
    @TableField("order_no")
    private String orderNo;
    @Column(name = "house_id")
    @TableField("house_id")
    private Integer houseId;
    @Column(name = "tenant_id")
    @TableField("tenant_id")
    private Integer tenantId;
    @Column(name = "landlord_id")
    @TableField("landlord_id")
    private Integer landlordId;
    @Column(name = "start_date")
    @TableField("start_date")
    private LocalDate startDate;
    @Column(name = "end_date")
    @TableField("end_date")
    private LocalDate endDate;
    @Column(name = "rent_price")
    @TableField("rent_price")
    private BigDecimal rentPrice;
    private BigDecimal deposit;
    private String status;
    @Column(name = "created_at")
    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField(exist = false)
    private String houseTitle;
    @TableField(exist = false)
    private String houseNo;
    @TableField(exist = false)
    private String tenantName;
    @TableField(exist = false)
    private String landlordName;
}
