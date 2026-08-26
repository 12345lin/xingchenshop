package com.wmm.userservice.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wmm.userservice.domain.po.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 用户表 Mapper 接口
 * </p>
 *
 * @author wmm
 * @since 2023-05-05
 */
public interface UserMapper extends BaseMapper<User> {
    /**
     * 扣减余额（余额不足时影响行数为0，业务层据此抛异常）
     */
    @Update("update user set balance = balance - #{totalFee} where id = #{userId} and balance >= #{totalFee}")
    int updateMoney(@Param("userId") Long userId, @Param("totalFee") Integer totalFee);
}