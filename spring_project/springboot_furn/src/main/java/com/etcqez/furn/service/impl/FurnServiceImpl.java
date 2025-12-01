package com.etcqez.furn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.etcqez.furn.bean.Furn;
import com.etcqez.furn.mapper.FurnMapper;
import com.etcqez.furn.service.FurnService;
import org.springframework.stereotype.Service;

@Service
public class FurnServiceImpl
        extends ServiceImpl<FurnMapper, Furn>
        implements FurnService {
}
