package com.etcqez.furn.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.etcqez.furn.bean.Furn;
import com.etcqez.furn.service.FurnService;
import com.etcqez.furn.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@Slf4j
public class FurnController {

    @Resource
    private FurnService furnService;

    @PostMapping("/save")
    public Result save(@RequestBody Furn furn) {

        log.info("furn = {}", furn);
        furnService.save(furn);
        return Result.success();
    }

    @RequestMapping("/furns")
    public Result listFurns() {

        List<Furn> list = furnService.list();
        return Result.success(list);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Furn furn) {

        furnService.updateById(furn);
        return Result.success();
    }

    @GetMapping("/find/{id}")
    @ResponseBody
    public Result findById(@PathVariable("id") Integer id) {
        Furn furn = furnService.getById(id);
        return Result.success(furn);
    }

    @DeleteMapping("/del/{id}")
    @ResponseBody
    public Result del(@PathVariable Integer id) {

        furnService.removeById(id);
        return Result.success();
    }

    @ResponseBody
    @GetMapping("/furnsByPage")
    public Result listFurnByPage(@RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "5") Integer pageSize) {

        Page<Furn> page = furnService.page(new Page<>(pageNum, pageSize));
        return Result.success(page);
    }

    @GetMapping("/furnBySearchPage")
    public Result listFurnsByConditionPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize,
            @RequestParam(defaultValue = "") String search) {

        //先创建QueryWrapper，可以将我们的检索条件封装到QueryWrapper
        QueryWrapper<Furn> queryWrapper = Wrappers.query();
        if(StringUtils.hasText(search)) {
            queryWrapper.like("name", search);
        }

        Page<Furn> page = furnService.page(new Page<>(pageNum, pageSize), queryWrapper);
        return Result.success(page);
    }
}
