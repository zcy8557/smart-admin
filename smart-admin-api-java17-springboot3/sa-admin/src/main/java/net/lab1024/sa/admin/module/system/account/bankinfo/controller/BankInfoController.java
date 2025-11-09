package net.lab1024.sa.admin.module.system.account.bankinfo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import net.lab1024.sa.admin.constant.AdminSwaggerTagConst;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.form.BankInfoAddForm;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.form.BankInfoUpdateForm;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.vo.BankInfoVO;
import net.lab1024.sa.admin.module.system.account.bankinfo.service.BankInfoService;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

/**
 * 员工银行账户
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@RestController
@Tag(name = AdminSwaggerTagConst.System.SYSTEM_BANK_INFO)
public class BankInfoController {

    @Resource
    private BankInfoService bankInfoService;

    @GetMapping("/employee/bank-info/list")
    @Operation(summary = "查询员工银行账户列表 @author 卓大")
    public ResponseDTO<List<BankInfoVO>> queryList(@RequestParam(required = false) String keywords) {
        return bankInfoService.queryList(keywords);
    }

    @PostMapping("/employee/bank-info/add")
    @Operation(summary = "添加员工银行账户 @author 卓大")
    public ResponseDTO<String> add(@Valid @RequestBody BankInfoAddForm form) {
        return bankInfoService.add(form);
    }

    @PostMapping("/employee/bank-info/update")
    @Operation(summary = "更新员工银行账户 @author 卓大")
    public ResponseDTO<String> update(@Valid @RequestBody BankInfoUpdateForm form) {
        return bankInfoService.update(form);
    }

    @PostMapping("/employee/bank-info/delete/{bankInfoId}")
    @Operation(summary = "删除员工银行账户 @author 卓大")
    public ResponseDTO<String> delete(@PathVariable Long bankInfoId) {
        return bankInfoService.delete(bankInfoId);
    }

}
