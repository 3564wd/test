package com.zhihao.metest.DataMapper;


import com.zhihao.metest.data.Data;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DataMapper {
    @Delete("delete from dept where id = #{id}")
    void delete(Integer id);

    @Select("select id,name,create_time,update_time from dept order by update_time desc")
      List<Data> findAll();
    @Insert(" insert into dept (name,create_time,update_time) values (#{name}, #{create_time}, #{update_time})")
    void insert(Data data);
}
