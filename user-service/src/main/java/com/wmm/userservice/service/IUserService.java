package com.wmm.userservice.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.wmm.userservice.domain.dto.LoginFormDTO;
import com.wmm.userservice.domain.po.User;
import com.wmm.userservice.domain.vo.UserLoginVO;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author wmm
 * @since 2023-05-05
 */
public interface IUserService extends IService<User> {

    UserLoginVO login(LoginFormDTO loginFormDTO);

    UserLoginVO me();

    void deductMoney(String pw, Integer totalFee);
}
