package com.guilin.healthc.mapper;

import com.guilin.healthc.domain.Users;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UsersMapperTest {

    @Autowired
    UsersMapper usersMapper;

   // Users selectByPrimaryKey(String userId);
    @Test
    void testSelectByPrimaryKey(){  //  main方法
        // 1. 先验证 mapper 注入成功（不为 null）
        assertNotNull(usersMapper, "Mapper 注入失败！");

        // 2. 准备测试数据 → 写你数据库真实存在的 userId
        String userId = "12345671111";

        // 3. 调用方法
        Users user = usersMapper.selectByPrimaryKey(userId);

        // 4. 断言：结果不能为 null（表示查询成功）
        assertNotNull(user, "根据主键查询用户失败！未查到数据");

        // 5. 更多断言（规范写法）
        assertNotNull(user.getUserId(), "用户ID不能为空");
        assertNotNull(user.getRealName(), "用户姓名不能为空");

        // 6. 输出查看
        System.out.println("====== 测试成功 ======");
        System.out.println("用户姓名：" + user.getRealName());
        System.out.println("用户手机号：" + user.getUserId());
    }
}

