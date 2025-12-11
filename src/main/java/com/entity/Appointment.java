package com.entity;

//预约记录实体类

public class Appointment {
    private int id; //预约记录id，自增
    private int patient_id; //预约患者id
    private String patient_name; //预约患者姓名（数据库中没有）
    private int doctor_id; //预约医生id
    private String doctor_name; //预约医生姓名（数据库中没有）
    private int department_id; //预约科室id
    private String department_name; //预约科室名称（数据库中没有）
    private String appointment_date; //预约日期
    private String time_slot; //预约时间段
    private double fee; //预约费用
    private String pay_status; //支付状态：未支付unpaid，已支付paid
    private String status; //预约状态：待处理waiting，完成done，取消canceled

    public Appointment() {
        this.fee=20.00;
        this.pay_status="unpaid";
        this.status="waiting";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public String getPatient_name() {
        return patient_name;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public String getDepartment_name() {
        return department_name;
    }

    public void setDepartment_name(String department_name) {
        this.department_name = department_name;
    }


    public String getAppointment_date() {
        return appointment_date;
    }

    public void setAppointment_date(String appointment_date) {
        this.appointment_date = appointment_date;
    }

    public String getTime_slot() {
        return time_slot;
    }

    public void setTime_slot(String time_slot) {
        this.time_slot = time_slot;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public String getPay_status() {
        return pay_status;
    }

    public void setPay_status(String pay_status) {
        this.pay_status = pay_status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
