package net.lab1024.sa.admin.module.system.account.bankinfo.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import net.lab1024.sa.base.module.support.datamasking.DataMasking;
import net.lab1024.sa.base.module.support.datamasking.DataMaskingTypeEnum;

import java.time.LocalDateTime;

/**
 * 员工银行账户信息 VO
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
public class BankInfoVO {

    @Schema(description = "银行账户ID")
    private Long bankInfoId;

    @Schema(description = "员工ID")
    private Long employeeId;

    @Schema(description = "银行名称")
    private String bankName;

    @Schema(description = "账户名称")
    private String accountName;

    @Schema(description = "账号")
    @DataMasking(DataMaskingTypeEnum.BANK_CARD)
    private String accountNumber;

    @Schema(description = "支行")
    private String branch;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "是否默认账户")
    private Boolean defaultFlag;

    @Schema(description = "禁用状态")
    private Boolean disabledFlag;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

}
