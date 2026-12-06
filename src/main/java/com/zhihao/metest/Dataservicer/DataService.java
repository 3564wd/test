package com.zhihao.metest.Dataservicer;



import com.zhihao.metest.data.Data;

import java.util.List;

public interface DataService {
     void insert( Data data);
     void delete(Integer id) ;


     List<Data> findAll();

     List<Data> updata(Integer id);

     void UPdata(Data data);
}
