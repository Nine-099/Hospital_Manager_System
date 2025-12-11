package com.service;

/*预约记录服务类
 * 1.创建预约记录
 * 2.患者查询预约挂号记录（科室、状态、支付状态）
 * 3.医生查询预约挂号记录（患者、预约日期、预约时段）
 * 4.患者查询未支付预约挂号记录
 * 5.患者进行缴费后更新预约挂号记录
 */

import com.entity.Appointment;
import com.dao.AppointmentDao;
import java.util.List;

public class AppointmentService{
    private AppointmentDao appointmentDao = new AppointmentDao();

    //创建预约记录
    public boolean createAppointment(int patientId, int doctorId, int departmentId, String appointmentDate, String timeSlot){
        Appointment appointment = new Appointment();
        appointment.setPatient_id(patientId);
        appointment.setDoctor_id(doctorId);
        appointment.setDepartment_id(departmentId);
        appointment.setAppointment_date(appointmentDate);
        appointment.setTime_slot(timeSlot);
        return appointmentDao.create(appointment);
    }

    //患者查询本人预约记录
    public List<Appointment> patientQueryAppointments(int patientId, int departmentId, String status, String payStatus) {
        return appointmentDao.patientQueryAppointments(patientId, departmentId, status, payStatus);
    }

    //医生查询接诊记录
    public List<Appointment> doctorQueryAppointments(int patientId, int departmentId, String status, String payStatus) {
        return appointmentDao.doctorQueryAppointments(patientId, departmentId, status, payStatus);
    }

    //患者查询未支付的预约记录
    public List<Appointment> findUnpaidAppointmentsByPatient(int patientId) {
        return appointmentDao.findUnpaidAppointmentsByPatient(patientId);
    }

    //更新预约记录的支付状态
    public boolean updatePaymentStatus(int appointmentId, String payStatus) {
        return appointmentDao.updatePaymentStatus(appointmentId, payStatus);
    }
}