package com.tjdz.chapter04.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "houses")
@TableName("houses")
public class House implements Serializable {
    @Id
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String title;
    @Column(name = "house_no")
    @TableField("house_no")
    private String houseNo;
    private String type;
    private BigDecimal area;
    private Integer bedrooms;
    @Column(name = "living_rooms")
    @TableField("living_rooms")
    private Integer livingRooms;
    private Integer floor;
    @Column(name = "total_floors")
    @TableField("total_floors")
    private Integer totalFloors;
    @Column(name = "rent_price")
    @TableField("rent_price")
    private BigDecimal rentPrice;
    private BigDecimal deposit;
    private String province;
    private String city;
    private String district;
    private String address;
    private String orientation;
    private String decoration;
    @Column(name = "has_elevator")
    @TableField("has_elevator")
    private Integer hasElevator;
    @Column(name = "has_parking")
    @TableField("has_parking")
    private Integer hasParking;
    @Column(name = "has_heating")
    @TableField("has_heating")
    private Integer hasHeating;
    @Column(name = "has_ac")
    @TableField("has_ac")
    private Integer hasAc;
    @Column(name = "has_wifi")
    @TableField("has_wifi")
    private Integer hasWifi;
    @Column(name = "has_balcony")
    @TableField("has_balcony")
    private Integer hasBalcony;
    private String description;
    @Column(name = "cover_image")
    @TableField("cover_image")
    private String coverImage;
    private String status;
    @Column(name = "landlord_id")
    @TableField("landlord_id")
    private Integer landlordId;
    @Column(name = "created_at")
    @TableField("created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    @TableField("updated_at")
    private LocalDateTime updatedAt;

    @TableField(exist = false)
    private String landlordName;
}
