package com.zhihao.metest.Dataservicer;



import com.zhihao.metest.DataConterller.DataConterller;
import com.zhihao.metest.DataMapper.DataMapper;
import com.zhihao.metest.data.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class  DataServiceImpl implements DataService {
    @Autowired
    public com.zhihao.metest.DataMapper.DataMapper dataMapper;


    @Override
    public void delete(Integer id) {
        dataMapper.delete(id);
    }
    @Override
    public void insert( Data data){
        data.setCreate_time(LocalDateTime.now());
        data.setUpdate_time(LocalDateTime.now());
        dataMapper.insert(data);

    }


    @Override
    public List<Data> findAll() {

        return dataMapper.findAll();
    }

    @Override
    public List<Data> updata(Integer id) {
        return dataMapper.updata(id);
    }

    @Override
    public void UPdata(Data data) {
        data.setUpdate_time(LocalDateTime.now());

        dataMapper.UPdata(data);
    }
}
