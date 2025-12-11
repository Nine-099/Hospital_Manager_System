package com.dao;

/*医生数据访问实现类
 * 1.通过科室id、值班日期id、值班时间id查询医生
 * 2.查找所有医生
 */

import com.entity.Doctor;
import com.util.JDBCUtil;

import java.util.List;

public class DoctorDao{
    //根据值班科室和日期查找值班医生
    public List<Doctor> findInSchedule(int department_id, String duty_date, String time_slot){
        String sql="select d.*,u.real_name from doctor d " +
                "join user u on d.user_id = u.id " +
                "join schedule s on d.id = s.doctor_id " +
                "where s.department_id=? and s.duty_date=? and s.time_slot=?";
        return JDBCUtil.executeQuery(sql, Doctor.class, department_id, duty_date, time_slot);
    }

    //查找所有医生
    public List<Doctor> findAll() {
        String sql = "select d.*,u.real_name from doctor d join user u on d.user_id = u.id";
        return JDBCUtil.executeQuery(sql, Doctor.class);
    }
}
