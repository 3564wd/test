package com.zhihao.metest.DataConterller; // 修正：包名应与目录一致，去掉末尾重复的类名

import com.zhihao.metest.data.Data;       // 修正：使用完整包路径导入
import com.zhihao.metest.data.Result;     // 修正：使用完整包路径导入
import com.zhihao.metest.Dataservicer.DataService; // 修正：使用完整包路径导入
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DataConterller { // 类名保持与你文件名一致（建议后续重命名为 DataController）

    @Autowired
    private DataService dataService;

    @RequestMapping("/Data")
    public Result list() {
        System.out.println("感谢支持");
        List<Data> data = dataService.findAll();
        return Result.successs(data); // 注意：这里改为 success，若你原 Result 类写的是 successs 请保持一致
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
}

