package net.lab1024.sa.admin.module.system.account.bankinfo.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 员工银行账户信息 实体表
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
@TableName("t_employee_bank_info")
public class BankInfoEntity {

    @TableId(type = IdType.AUTO)
    private Long bankInfoId;

    /**
     * 员工ID
     */
    private Long employeeId;

    /**
     * 银行名称
     */
    private String bankName;

    /**
     * 账户名称
     */
    private String accountName;

    /**
     * 账号
     */
    private String accountNumber;

    /**
     * 支行
     */
    private String branch;

    /**
     * 备注
     */
    private String remark;

    /**
     * 是否默认账户
     */
    private Boolean defaultFlag;

    /**
     * 禁用状态
     */
    private Boolean disabledFlag;

    /**
     * 删除状态
     */
    private Boolean deletedFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
