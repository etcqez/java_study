package org.example.furn.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.example.furn.bean.Furn;
import org.example.furn.bean.Msg;
import org.example.furn.service.FurnService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class FurnController {

    @Resource
    private FurnService furnService;

    @PostMapping("/save")
    @ResponseBody
    public Msg sava(@Validated @RequestBody Furn furn, Errors errors) {

        //@Validated代表会校验furn
        //Errors是所有字段的错误信息
        Map<String, Object> map = new HashMap<>();
        List<FieldError> fieldErrors = errors.getFieldErrors();
        for (FieldError fieldError : fieldErrors) {
            map.put(fieldError.getField(),fieldError.getDefaultMessage());
        }

        if(map.isEmpty()) {//没有错误，通过
            furnService.save(furn);
            return Msg.success();
        } else {
            return Msg.fail().add("errMsg", map);
        }
    }

    @RequestMapping("/furns")
    @ResponseBody
    public Msg listFurns() {
        List<Furn> furnList = furnService.findAll();
        Msg msg = Msg.success();
        msg.add("furnList", furnList);
        return msg;
    }

    @PutMapping("/update")
    @ResponseBody
    public Msg update(@RequestBody Furn furn) {
        furnService.update(furn);
        return Msg.success();
    }

    @GetMapping("/find/{id}")
    @ResponseBody
    public Msg findById(@PathVariable("id") Integer id) {
        Furn furn = furnService.findById(id);
        Msg msg = Msg.success();
        msg.add("furn", furn);
        return msg;
    }

    @DeleteMapping("/del/{id}")
    @ResponseBody
    public Msg del(@PathVariable Integer id) {

        furnService.del(id);
        return Msg.success();
    }

    @ResponseBody
    @RequestMapping("/furnsByPage")
    public Msg listFurnByPage(@RequestParam(defaultValue = "1") Integer pageNum,
                              @RequestParam(defaultValue = "5") Integer pageSize) {

        //设置分页参数
        PageHelper.startPage(pageNum, pageSize);

        //会根据分页参数来计算 limit ?, ? 在发出SQL语句时，会带上limit
        List<Furn> furnList = furnService.findAll();

        //将分页查询的结果，封装到PageInfo
        PageInfo pageInfo = new PageInfo(furnList, pageSize);
        return Msg.success().add("pageInfo", pageInfo);
    }

    @ResponseBody
    @RequestMapping("/furnsByConditionPage")
    public Msg listFurnByConditionPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "5") Integer pageSize,
                                       @RequestParam(defaultValue = "") String search) {

        //设置分页参数
        PageHelper.startPage(pageNum, pageSize);

        //会根据分页参数来计算 limit ?, ? 在发出SQL语句时，会带上limit
        List<Furn> furnList = furnService.findByCondition(search);

        //将分页查询的结果，封装到PageInfo
        PageInfo pageInfo = new PageInfo(furnList, pageSize);
        return Msg.success().add("pageInfo", pageInfo);
    }
}
