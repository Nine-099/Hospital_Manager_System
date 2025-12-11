package com.service;

/*医生服务类
 * 1.通过科室id、值班日期id、值班时间id查询医生
 * 2.查找所有医生
 */

import com.entity.Doctor;
import com.dao.DoctorDao;

import java.util.List;

public class DoctorService{
    private DoctorDao doctorDao=new DoctorDao();

    //查找值班医生
    public List<Doctor> findInSchedule(int department_id, String duty_date, String duty_time){
        return doctorDao.findInSchedule(department_id, duty_date, duty_time);
    }

    //查找所有医生
    public List<Doctor> findAll(){
        return doctorDao.findAll();
    }
}
