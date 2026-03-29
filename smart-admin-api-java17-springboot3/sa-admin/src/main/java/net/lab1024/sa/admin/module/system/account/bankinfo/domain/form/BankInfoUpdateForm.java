package net.lab1024.sa.admin.module.system.account.bankinfo.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 更新员工银行账户
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
public class BankInfoUpdateForm {

    @Schema(description = "银行账户ID")
    @NotNull(message = "银行账户ID不能为空")
    private Long bankInfoId;

    @Schema(description = "银行名称")
    @NotBlank(message = "银行名称不能为空")
    @Length(max = 255, message = "银行名称最多255字符")
    private String bankName;

    @Schema(description = "账户名称")
    @NotBlank(message = "账户名称不能为空")
    @Length(max = 255, message = "账户名称最多255字符")
    private String accountName;

    @Schema(description = "账号")
    @NotBlank(message = "账号不能为空")
    @Length(max = 255, message = "账号最多255字符")
    private String accountNumber;

    @Schema(description = "支行")
    @Length(max = 255, message = "支行最多255字符")
    private String branch;

    @Schema(description = "备注")
    @Length(max = 255, message = "备注最多255字符")
    private String remark;

    @Schema(description = "是否默认账户")
    private Boolean defaultFlag;

}
