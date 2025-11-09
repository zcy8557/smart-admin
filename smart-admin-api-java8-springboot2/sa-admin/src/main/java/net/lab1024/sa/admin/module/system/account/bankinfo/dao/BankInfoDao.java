package net.lab1024.sa.admin.module.system.account.bankinfo.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.entity.BankInfoEntity;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.vo.BankInfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 员工银行账户 dao
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Mapper
public interface BankInfoDao extends BaseMapper<BankInfoEntity> {

    /**
     * 查询员工银行账户列表
     */
    List<BankInfoVO> queryList(@Param("employeeId") Long employeeId, @Param("keywords") String keywords);

    /**
     * 根据ID和员工ID查询
     */
    BankInfoEntity selectByIdAndEmployee(@Param("bankInfoId") Long bankInfoId, @Param("employeeId") Long employeeId);

    /**
     * 检查账号是否已存在
     */
    Integer checkAccountNumberExists(@Param("employeeId") Long employeeId, @Param("accountNumber") String accountNumber, @Param("bankInfoId") Long bankInfoId);

}
