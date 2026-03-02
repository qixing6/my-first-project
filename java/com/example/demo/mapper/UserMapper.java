package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
// 导入Options注解：用来配置插入的额外规则（比如自增ID）
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface UserMapper {
    // 查询所有用户
    @Select("SELECT * FROM user")
    List<User> findAll();
    /*你调用 userMapper.findAll()。
    MyBatis 执行 SELECT * FROM user，从数据库拿到多条用户记录。
    MyBatis 自动把每条记录封装成一个 User 对象。
    最后把所有 User 对象装进一个 List 里返回给你。*/

    // 根据ID查询用户
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(String id);
    /*
    这里的返回类型是 User，因为根据 ID 查询，最多只会返回一条记录，所以直接返回一个 User 对象即可。
    #{id} 是 MyBatis 的参数占位符，它会安全地把方法参数 Integer id 的值替换到 SQL 语句中，
    防止 SQL 注入。
     */
    @Insert("INSERT INTO user(name,age,gender,phone) VALUES (#{name},#{age},#{gender},#{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    /*
    这个方法的作用是向数据库中插入一条新的用户记录。
    @Insert 注解中的 SQL 语句会将 User 对象中的 name、age、gender 和 phone 属性的值插入到 user 表中
    @Options 注解的 useGeneratedKeys = true 表示 MyBatis 会自动获取数据库生成的主键值，并将其设置到 User 对象的 id 属性中。
        这个方法的返回值是 int，表示受影响的行数，通常情况下，如果插入成功，返回值应该是 1
     */
    @Delete("DELETE FROM user WHERE id=#{id}")
    int deleteById(Integer id);

    @Update("UPDATE user SET name=#{name}, age=#{age}, gender=#{gender}, phone=#{phone} WHERE id=#{id}")
    int update(User user);
}
