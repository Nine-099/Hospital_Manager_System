package com.dao;

/*科室数据访问类
 * 1.查询所有科室
 */

import com.entity.Department;
import com.util.JDBCUtil;

import java.util.List;

public class DepartmentDao{
    //查找所有科室
    public List<Department> findAll() {
        String sql="select * from department"; //查询所有科室信息
        return JDBCUtil.executeQuery(sql, Department.class);
    }
}