package com.example.controller;

import com.example.config.Product;
import com.example.config.ProductService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.GetExchange;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
@RestController
public class HelloController
{
    private ProductService productService;
    public HelloController(ProductService productService)
    {
        this.productService=productService;
    }
    Logger logger=Logger.getLogger(HelloController.class.getName());
    @GetMapping("/hello")
    public String hello()
    {
        return "home.html";
    }

    @GetMapping("getcontext")
    public String getContext()
    {
        SecurityContext context= SecurityContextHolder.getContext();
        Authentication authentication=context.getAuthentication();

        return "Hello\t"+ authentication.getName() + "!";
    }

    @GetMapping("getcontext1")
    public String getContext(Authentication authentication1)
    {
        return "Hello\t"+ authentication1.getName() + "!";
    }


    @GetMapping("/Bye")
    @Async
    public void bye()
    {
        SecurityContext context=SecurityContextHolder.getContext();
        String username=context.getAuthentication().getName();
       System.out.println(Thread.currentThread().getName());
        System.out.println(username);
    }

    @PostMapping("/a")
    public String postEndpointA() {
        return "Works!";
    }
    @GetMapping("/a")
    public String getEndpointA() {
        return "Works!";
    }
    @GetMapping("/a/b")
    public String getEnpointB() {
        return "Works!";
    }
    @GetMapping("/a/b/c")
    public String getEnpointC() {
        return "Works!";
    }

    @GetMapping("/product/{code}")
    public String productCode(@PathVariable String code) {
        return code;
    }

    @GetMapping("/video/{country}/{language}")
    public String video(@PathVariable String country,
                        @PathVariable String language) {
        return "Video allowed for " + country + " " + language;
    }

    @GetMapping("/hey")
    public String gethey()
    {
        return "GET HEY";
    }

    @PostMapping("/hey")
    public String posthey()
    {
        return "GET HEY FROM POST";
    }

    @PostMapping("/test")
    @ResponseBody
    @CrossOrigin("http://localhost:8080")
    public String test() {
        logger.info("Test method called");
        return "HELLO";
    }

    @GetMapping("/sell")
    public List<Product> sellProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("beer", "nikolai"));
        products.add(new Product("candy", "nikolai"));
        products.add(new Product("chocolate", "julien"));
        return productService.sellProducts(products);
    }

    @GetMapping("/find")
    public List<Product> findProducts() {
        return productService.findProducts();
    }

    @GetMapping("/callback")
    public String callback(@RequestParam String code) {
        return "Authorization Code: " + code;
    }

    @GetMapping("/demo")
    public String demo() {
        return "Demo";
    }

    @GetMapping("/")
    public String home() {
        return "index.html";
    }

}


