package com.yjx.note.dao;

import com.yjx.note.po.NoteType;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NoteTypeDao {
    List<NoteType> queryNoteTypeList(Integer userId);
    int deleteNoteTypeById(String typeId);

    long queryNoteCountByTypeId(String typeId);

    NoteType checkTypeName(@Param("typeName") String typeName,@Param("userId") Integer userId);

    Integer insertNoteType(NoteType noteType);

    Integer updateType(@Param("typeName") String typeName, @Param("typeId") String typeId);
}
