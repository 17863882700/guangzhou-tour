package com.gz.tour.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * SPA 前端回退控制器：
 * Vue history 路由在浏览器直接访问或刷新子路径时，返回 index.html，由前端路由接管。
 * 静态资源（/assets、/uploads）与 REST 接口由各自的处理器优先处理，不在此拦截。
 */
@Controller
public class SpaFallbackController {

    @GetMapping({"/", "/{path:[^\\.]*}", "/{path:[^\\.]*}/{sub:[^\\.]*}"})
    public String spaFallback() {
        return "forward:/index.html";
    }
}
