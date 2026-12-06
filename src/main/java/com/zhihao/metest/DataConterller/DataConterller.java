package com.zhihao.metest.DataConterller; // 修正：包名应与目录一致，去掉末尾重复的类名

import com.zhihao.metest.data.Data;       // 修正：使用完整包路径导入
import com.zhihao.metest.data.Result;     // 修正：使用完整包路径导入
import com.zhihao.metest.Dataservicer.DataService; // 修正：使用完整包路径导入
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class DataConterller { // 类名保持与你文件名一致（建议后续重命名为 DataController）

    @Autowired
    private DataService dataService;

    @RequestMapping("/Data")
    public Result list() {
        log.info("感谢支持");
        List<Data> data = dataService.findAll();
        return Result.successs(data);
    }
    @DeleteMapping("/depts")
    public Result delete(Integer id)
    {
        dataService.delete(id);
        return Result.error();
    }
    @PostMapping("/insert")
    public Result insert(@RequestBody Data data)
    {
        dataService.insert(data);
        return Result.error();
    }
    @GetMapping("/dept/{id}")
    public Result getInfo(@PathVariable("id") Integer id)
    {

        return Result.successs(dataService.updata(id));
    }
    @PutMapping("/UPDATA")
    public Result updata( @RequestBody Data data){
        dataService.UPdata(data);
        return Result.error();
    }
}


