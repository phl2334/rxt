package com.ssmp.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ssmp.bean.Result;
import com.ssmp.bean.User;
import com.ssmp.service.UserService;
import com.ssmp.util.BcryptUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private BcryptUtil bcryptUtil;

    // 新增
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        System.out.println("user:" + user);
        String pass = user.getPassword()  ;
        pass = bcryptUtil.bcrypt(pass);
        user.setPassword(pass);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        return Result.success(userService.save(user));
    }

    // 条件查询：名字等于张三，年龄大于18
    @GetMapping("/query/{user_name}")
    public List<User> query(@PathVariable("user_name") String user_name) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserName, user_name);
        return userService.list(wrapper);
    }

    // 根据id查询
    @GetMapping("/{id}")
    public Result getById(@PathVariable("id") Long id) {
        return Result.success(userService.getById(id));
    }
//
//    // 查询全部
//    @GetMapping("/list")
//    public Result listAll() {
//        return Result.success(userService.list());
//    }
//
    //登录
    @PostMapping("/login")
    public Result login(@RequestParam("userName") String userName , @RequestParam("pass") String pass,@RequestParam("type") String type ) {
        System.out.println("userName:" + userName + "::pass:" + pass + "type:" + type);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUserName, userName);

        //跟你登录名查询用户
        User user = userService.getOne(wrapper);
        if(user == null)
            //说明此用户不存在
            return Result.fail(404, "此用户不存在，请检查输入") ;
        else{
            //说明用户是存在的
            //判断密码
            if("ming".equals(type)){
                //说明页面传递的是明文
                if(!bcryptUtil.matchPassword(pass, user.getPassword()))
                    return Result.fail(500, "密码错误") ;
            }else{
                //说明页面传递的密码是密文
                if(!user.getPassword().equals(pass))
                    return Result.fail(500, "密码错误") ;
            }

            //是合法用户
            return Result.success(user) ;
        }
    }
//
//    // 根据id修改
//    @PutMapping("/update")
//    public boolean update() {
//        User user = new User();
//        user.setId(1);
//        user.setAge(22);
//        return userService.updateById(user);
//    }
//
//    // 条件修改：把名字为张三的年龄改成25
//    @PutMapping("/updateByWrapper")
//    public boolean updateByCond() {
//        LambdaUpdateWrapper<User> wrapper = new LambdaUpdateWrapper<>();
//        wrapper.eq(User::getName, "张三")
//                .set(User::getAge, 25);
//        return userService.update(wrapper);
//    }
//
//    // 根据id删除
//    @DeleteMapping("/{id}")
//    public boolean delete(@PathVariable("id") Long id) {
//        return userService.removeById(id);
//    }
//
//    // 批量删除
//    @DeleteMapping("/batch")
//    public boolean deleteBatch() {
//        return userService.removeByIds(List.of(1L,2L,3L));
//    }
}