package com.dao;

/*预约数据访问类
 * 1.创建预约记录
 * 2.患者查询预约挂号记录（科室、状态、支付状态）
 * 3.医生查询预约挂号记录（患者、预约日期、预约时段、默认只显示已支付的预约记录）
 * 4.患者查询未支付预约挂号记录
 * 5.患者进行缴费后更新预约挂号记录
 */

import com.entity.Appointment;

import com.util.JDBCUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class AppointmentDao{
    //创建预约记录
    public boolean create(Appointment appointment){
        String sql = "insert into appointment(patient_id, doctor_id, department_id, " +
                "appointment_date, time_slot, fee, pay_status, status) values(?,?,?,?,?,?,?,?)";
        int result = JDBCUtil.executeUpdate(sql, appointment.getPatient_id(), appointment.getDoctor_id(), appointment.getDepartment_id(), appointment.getAppointment_date(),
                appointment.getTime_slot(), appointment.getFee(), appointment.getPay_status(), appointment.getStatus());
        if(result!=-1) return true;
        else{
            System.out.println("创建预约记录失败：");
            return false;
        }
    }

    //患者查询预约记录
    public List<Appointment> patientQueryAppointments(int patientId, int departmentId, String status, String payStatus){
        StringBuilder sql = new StringBuilder();
        sql.append("select a.*, u.real_name as doctor_name, d.name as department_name ");
        sql.append("from appointment a ");
        sql.append("join doctor doc on a.doctor_id = doc.id ");
        sql.append("join user u on doc.user_id = u.id ");
        sql.append("join department d on a.department_id = d.id ");
        sql.append("where a.patient_id=? ");

        List<Object> params = new ArrayList<>();
        params.add(patientId);
        if(departmentId!=-1){
            sql.append("and a.department_id=? ");
            params.add(departmentId);
        }
        if(status!=null && !status.isEmpty()){
            sql.append("and a.status=? ");
            params.add(status);
        }
        if(payStatus!=null && !payStatus.isEmpty()){
            sql.append("and a.pay_status=? ");
            params.add(payStatus);
        }

        sql.append("order by a.id desc");
        return JDBCUtil.executeQuery(sql.toString(), Appointment.class, params.toArray());
    }

    //医生查询接诊记录
    public List<Appointment> doctorQueryAppointments(int doctorId, int patientId, String date, String time){
        StringBuilder sql = new StringBuilder();
        sql.append("select a.*, p.real_name as patient_name ");
        sql.append("from appointment a ");
        sql.append("join doctor doc on a.doctor_id = doc.id ");
        sql.append("join user u on doc.user_id = u.id ");
        sql.append("join user p on a.patient_id = p.id ");
        sql.append("where u.id=? ");

        List<Object> params = new ArrayList<>();
        params.add(doctorId);
        if(patientId!=-1){
            sql.append("and a.patient_id=? ");
            params.add(patientId);
        }
        if(date!=null && !date.isEmpty()){
            sql.append("and a.appointment_date=? ");
            try {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date appointmentDate = dateFormat.parse(date);
                params.add(appointmentDate);
            }catch (Exception ex){
                System.out.println("日期转换失败：");
                ex.printStackTrace();
            }
        }
        if(time!=null && !time.isEmpty()){
            sql.append("and a.time_slot=? ");
            params.add(time);
        }

        sql.append("order by a.id desc");
        return JDBCUtil.executeQuery(sql.toString(), Appointment.class, params.toArray());
    }

    //患者查找未支付的预约记录
    public List<Appointment> findUnpaidAppointmentsByPatient(int patientId) {
        String sql = "select a.*, u.real_name as doctor_name, d.name as department_name" +
                " from appointment a " +
                "join doctor doc on a.doctor_id = doc.id " +
                "join user u on doc.user_id = u.id " +
                "join department d on a.department_id = d.id " +
                "where a.patient_id=? and a.pay_status=? " +
                "order by a.id desc";
        return JDBCUtil.executeQuery(sql, Appointment.class, patientId, "unpaid");
    }

    //更新预约记录的支付状态
    public boolean updatePaymentStatus(int appointmentId, String payStatus) {
        String sql = "update appointment set pay_status=? where id=? order by id desc";
        int result = JDBCUtil.executeUpdate(sql, payStatus, appointmentId);
        if(result!=-1) return true;
        else{
            System.out.println("更新支付状态失败：");
            return false;
        }
    }
}