package com.cgy.hellomp.service.impl;

import com.cgy.hellomp.entity.User;
import com.cgy.hellomp.service.UseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UseServiceImplTest {

    @Autowired
    private UseService useService;

    @Test
    public void testById() {
        System.out.println(useService.getById(2));
    }

    @Test
    public void saveOrUpdate(){
        User user1 = useService.getById(2);
        user1.setName("cgy");

        User user2 = new User();
        user2.setName("lisi");
        user2.setAge(18);
        user2.setEmail("lisi@email.com");

        useService.saveOrUpdate(user1);
        useService.saveOrUpdate(user2);
    }

    @Test
    public void testSaveBatch(){
        User user1 = new User();
        user1.setName("dongdong");
        user1.setAge(49);
        user1.setEmail("dongdong@email.com");

        User user2 = new User();
        user2.setName("nannan");
        user2.setAge(29);
        user2.setEmail("nannan@email.com");

        List<User> users = List.of(user1, user2);
        useService.saveBatch(users);
    }

}