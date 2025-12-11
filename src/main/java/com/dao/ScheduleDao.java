package com.dao;

/*医生值班数据访问实现类
 * 1.通过科室id查询值班日期
 * 2.查找所有值班信息
 */

import com.entity.Schedule;
import com.util.JDBCUtil;

import java.util.List;

public class ScheduleDao{
    //根据科室查找值班信息
    public List<Schedule> findScheduleByDepartmentId(int departmentId) {
        String sql = "select * from schedule where department_id=?";
        return JDBCUtil.executeQuery(sql, Schedule.class, departmentId);
    }

    //查找所有值班信息
    public List<Schedule> findAll() {
        String sql = "select * from schedule";
        return JDBCUtil.executeQuery(sql, Schedule.class);
    }
}
