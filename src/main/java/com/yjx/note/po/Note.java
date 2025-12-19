package com.yjx.note.po;
import lombok.*;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Note {
    private Integer noteId; // 主键，自增
    private String title; // 云记标题
    private String content; // 云记内容
    private Integer typeId; // 所属类型ID
    private Date pubTime; // 发布时间
    private Float lon; // 经度
    private Float lat; // 纬度
    private String typeName; // 类型名称（关联查询用）
}