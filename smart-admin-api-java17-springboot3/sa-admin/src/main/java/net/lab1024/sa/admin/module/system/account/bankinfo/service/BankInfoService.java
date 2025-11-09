package net.lab1024.sa.admin.module.system.account.bankinfo.service;

import net.lab1024.sa.admin.module.system.account.bankinfo.dao.BankInfoDao;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.entity.BankInfoEntity;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.form.BankInfoAddForm;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.form.BankInfoUpdateForm;
import net.lab1024.sa.admin.module.system.account.bankinfo.domain.vo.BankInfoVO;
import net.lab1024.sa.admin.module.system.account.bankinfo.manager.BankInfoManager;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.util.SmartBeanUtil;
import net.lab1024.sa.base.common.util.SmartRequestUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 员工银行账户 service
 *
 * @Author 1024创新实验室-主任: 卓大
 * @Date 2024-01-01 00:00:00
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright  <a href="https://1024lab.net">1024创新实验室</a>
 */
@Service
public class BankInfoService {

    @Resource
    private BankInfoDao bankInfoDao;

    @Resource
    private BankInfoManager bankInfoManager;

    /**
     * 查询员工银行账户列表
     */
    public ResponseDTO<List<BankInfoVO>> queryList(String keywords) {
        Long employeeId = SmartRequestUtil.getRequestUserId();
        List<BankInfoVO> list = bankInfoDao.queryList(employeeId, keywords);
        return ResponseDTO.ok(list);
    }

    /**
     * 添加员工银行账户
     */
    @Transactional(rollbackFor = Throwable.class)
    public ResponseDTO<String> add(BankInfoAddForm form) {
        Long employeeId = SmartRequestUtil.getRequestUserId();

        // 检查账号是否已存在
        Integer count = bankInfoDao.checkAccountNumberExists(employeeId, form.getAccountNumber(), null);
        if (count > 0) {
            return ResponseDTO.userErrorParam("该账号已存在");
        }

        BankInfoEntity entity = SmartBeanUtil.copy(form, BankInfoEntity.class);
        entity.setEmployeeId(employeeId);
        entity.setDeletedFlag(false);
        entity.setDisabledFlag(false);
        if (entity.getDefaultFlag() == null) {
            entity.setDefaultFlag(false);
        }

        // 如果设置为默认账户，取消其他默认账户
        if (Boolean.TRUE.equals(entity.getDefaultFlag())) {
            bankInfoDao.update(null, new com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper<BankInfoEntity>()
                    .set("default_flag", false)
                    .eq("employee_id", employeeId)
                    .eq("deleted_flag", false));
        }

        bankInfoManager.save(entity);
        return ResponseDTO.ok("添加成功");
    }

    /**
     * 更新员工银行账户
     */
    @Transactional(rollbackFor = Throwable.class)
    public ResponseDTO<String> update(BankInfoUpdateForm form) {
        Long employeeId = SmartRequestUtil.getRequestUserId();

        // 检查数据归属权
        BankInfoEntity existing = bankInfoDao.selectByIdAndEmployee(form.getBankInfoId(), employeeId);
        if (existing == null) {
            return ResponseDTO.userErrorParam("数据不存在或无访问权限");
        }

        // 检查账号是否已存在
        Integer count = bankInfoDao.checkAccountNumberExists(employeeId, form.getAccountNumber(), form.getBankInfoId());
        if (count > 0) {
            return ResponseDTO.userErrorParam("该账号已存在");
        }

        BankInfoEntity entity = SmartBeanUtil.copy(form, BankInfoEntity.class);
        entity.setEmployeeId(employeeId);

        // 如果设置为默认账户，取消其他默认账户
        if (Boolean.TRUE.equals(entity.getDefaultFlag())) {
            bankInfoDao.update(null, new com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper<BankInfoEntity>()
                    .set("default_flag", false)
                    .eq("employee_id", employeeId)
                    .eq("deleted_flag", false)
                    .ne("bank_info_id", form.getBankInfoId()));
        }

        bankInfoManager.updateById(entity);
        return ResponseDTO.ok("更新成功");
    }

    /**
     * 删除员工银行账户
     */
    @Transactional(rollbackFor = Throwable.class)
    public ResponseDTO<String> delete(Long bankInfoId) {
        Long employeeId = SmartRequestUtil.getRequestUserId();

        // 检查数据归属权
        BankInfoEntity existing = bankInfoDao.selectByIdAndEmployee(bankInfoId, employeeId);
        if (existing == null) {
            return ResponseDTO.userErrorParam("数据不存在或无访问权限");
        }

        BankInfoEntity entity = new BankInfoEntity();
        entity.setBankInfoId(bankInfoId);
        entity.setDeletedFlag(true);

        bankInfoManager.updateById(entity);
        return ResponseDTO.ok("删除成功");
    }

}
