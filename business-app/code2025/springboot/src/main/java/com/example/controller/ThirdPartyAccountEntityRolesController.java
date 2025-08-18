package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.persistence.entity.ThirdPartyAccountEntityRoles;
import com.example.service.ThirdPartyAccountEntityRolesService;

@RestController
@RequestMapping("/thirdPartyAccountRoles")
public class ThirdPartyAccountEntityRolesController {
    @Autowired
    private ThirdPartyAccountEntityRolesService thirdPartyAccountEntityRolesService;

    @PostMapping("/add")
    public String add(@RequestBody ThirdPartyAccountEntityRoles entity) {
        int result = thirdPartyAccountEntityRolesService.add(entity);
        return result > 0 ? "添加成功" : "添加失败";
    }

    @DeleteMapping("/byAccount/{thirdPartyAccountId}")
    public String deleteByAccount(@PathVariable Long thirdPartyAccountId) {
        int result = thirdPartyAccountEntityRolesService.deleteByThirdPartyAccountId(thirdPartyAccountId);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @DeleteMapping("/byRole/{roleId}")
    public String deleteByRole(@PathVariable Long roleId) {
        int result = thirdPartyAccountEntityRolesService.deleteByRoleId(roleId);
        return result > 0 ? "删除成功" : "删除失败";
    }

    @GetMapping("/byAccount/{thirdPartyAccountId}")
    public List<ThirdPartyAccountEntityRoles> getByAccount(@PathVariable Long thirdPartyAccountId) {
        return thirdPartyAccountEntityRolesService.findByThirdPartyAccountId(thirdPartyAccountId);
    }

    @GetMapping("/byRole/{roleId}")
    public List<ThirdPartyAccountEntityRoles> getByRole(@PathVariable Long roleId) {
        return thirdPartyAccountEntityRolesService.findByRoleId(roleId);
    }
}
