package com.zhihao.metest.DataMapper;


import com.zhihao.metest.data.Data;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DataMapper {
    @Delete("delete from dept where id = #{id}")
    void delete(Integer id);

    @Select("select id,name,create_time,update_time from dept order by update_time desc")
      List<Data> findAll();
    @Insert(" insert into dept (name,create_time,update_time) values (#{name}, #{create_time}, #{update_time})")
    void insert(Data data);
    @Select("Select*from dept where id = #{id}")
    List<Data> updata(Integer id);
    @Update("UPDATe dept set name = #{name}, update_time = #{update_time}  where id = #{id}")
    void UPdata(Data data);
}
