package com.ssmp.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ssmp.bean.Cart;
import com.ssmp.bean.Order;
import com.ssmp.bean.Result;
import com.ssmp.service.CartService;
import com.ssmp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // 加入购物车：同一人同一商品已存在则数量累加，否则新增一条
    @PostMapping("/add")
    public Result add(@RequestBody Cart cart) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getOwnName, cart.getOwnName())
                .eq(Cart::getOrderId, cart.getOrderId());
        Cart exist = cartService.getOne(wrapper);

        if (exist != null) {
            exist.setCount(exist.getCount() + cart.getCount());
            exist.setUpdateTime(new Date());
            cartService.updateById(exist);
        } else {
            cart.setCreateTime(new Date());
            cart.setUpdateTime(new Date());
            cartService.save(cart);
        }
        return Result.success();
    }

    // 查询某人的购物车，并关联商品信息一起返回
    @GetMapping("/list/{ownName}")
    public Result list(@PathVariable("ownName") String ownName) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getOwnName, ownName);
        List<Cart> carts = cartService.list(wrapper);

        List<Map<String, Object>> rows = new ArrayList<>();
        for (Cart c : carts) {
            Order o = orderService.getById(c.getOrderId());
            Map<String, Object> row = new HashMap<>();
            row.put("shoppingId", c.getShoppingId());
            row.put("orderId", c.getOrderId());
            row.put("count", c.getCount());
            row.put("ownName", c.getOwnName());
            if (o != null) {
                row.put("title", o.getTitle());
                row.put("content", o.getContent());
                row.put("price", o.getPrice());
                row.put("picture", o.getPicture());
            }
            rows.add(row);
        }
        return Result.success(rows);
    }

    // 修改数量；数量 <= 0 直接删除该条
    @PutMapping("/update")
    public Result update(@RequestBody Cart cart) {
        if (cart.getCount() != null && cart.getCount() <= 0) {
            cartService.removeById(cart.getShoppingId());
            return Result.success();
        }
        cart.setUpdateTime(new Date());
        cartService.updateById(cart);
        return Result.success();
    }

    // 删除一条购物车记录
    @DeleteMapping("/{shoppingId}")
    public Result delete(@PathVariable("shoppingId") Integer shoppingId) {
        cartService.removeById(shoppingId);
        return Result.success();
    }
}
