package com.service;

/*科室服务类
 * 1.查询所有科室
 */

import com.entity.Department;
import com.dao.DepartmentDao;

import java.util.List;

public class DepartmentService{
    private DepartmentDao departmentDao=new DepartmentDao();

    //查找所有科室
    public List<Department> findAll(){
        return departmentDao.findAll();
    }
}
