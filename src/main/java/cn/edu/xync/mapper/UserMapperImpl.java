package cn.edu.xync.mapper;

import cn.edu.xync.pojo.Order;
import cn.edu.xync.pojo.User;

import java.util.List;

public class UserMapperImpl implements UserMapper {

    @Override
    public List<User> findAllUsers() {
        System.out.println("findAllUsers");
        return null;
    }

    @Override
    public User findUserById(int id) {
        System.out.println("findUserByid " + id);
        return null;
    }

    @Override
    public List<Order> findAllOrdersWithUser() {
        return null;
    }

    public void init() {
        System.out.println("UserMapper init---------------");
    }

    public void destroy() {
        System.out.println("UserMapper shut down---------------");
    }
}
