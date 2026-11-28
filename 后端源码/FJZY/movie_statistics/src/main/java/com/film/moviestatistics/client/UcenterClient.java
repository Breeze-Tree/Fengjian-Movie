package com.film.moviestatistics.client;

import com.film.common.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Component
@FeignClient(name = "fjzy-filmservice", url = "http://localhost:9001")
public interface UcenterClient {
    //查询某一天的注册人数
    @GetMapping("/filmservice/user-info/countRegister/{day}")
    public R countRegister (@PathVariable("day") String day);
}
