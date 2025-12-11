package com.service;

/*值班信息服务类
 * 1.通过科室id，查询该科室的值班日期列表
 * 2.查找所有值班信息
 */

import com.entity.Schedule;
import com.dao.ScheduleDao;

import java.util.List;

public class ScheduleService{
    private ScheduleDao scheduleDao = new ScheduleDao();

    //根据科室查找值班信息
    public List<Schedule> findScheduleByDepartmentId(int departmentId) {
        return scheduleDao.findScheduleByDepartmentId(departmentId);
    }

    //查找所有值班信息
    public List<Schedule> findAll() {
        return scheduleDao.findAll();
    }
}
