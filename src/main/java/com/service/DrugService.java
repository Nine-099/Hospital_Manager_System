package com.service;

/*药品服务类
 * 1.查询所有药品
 * 2.通过id查询药品
 * 3.添加药品
 * 4.更新药品信息
 * 5.删除药品
 * 6.药品出库（减少库存）
 * 7.药品入库（增加库存）
 */

import com.dao.DrugDao;
import com.entity.Drug;
import java.util.List;

public class DrugService {
    private DrugDao drugDao = new DrugDao();

    //查询所有药品
    public List<Drug> findAll() {
        return drugDao.findAll();
    }

    //通过id查询药品
    public Drug findById(int id) {
        return drugDao.findById(id);
    }

    //添加药品
    public boolean add(Drug drug) {
        return drugDao.add(drug) > 0;
    }

    //更新药品信息
    public boolean update(Drug drug) {
        return drugDao.update(drug) > 0;
    }

    //删除药品
    public boolean delete(int id) {
        return drugDao.delete(id) > 0;
    }

    //药品出库（减少库存）
    public boolean drugOut(int id, int quantity) {
        Drug drug = drugDao.findById(id);
        if (drug != null && drug.getStock() >= quantity) {
            int newStock = drug.getStock() - quantity;
            return drugDao.updateStock(id, newStock) > 0;
        }
        return false;
    }

    //药品入库（增加库存）
    public boolean drugIn(int id, int quantity) {
        Drug drug = drugDao.findById(id);
        if (drug != null) {
            int newStock = drug.getStock() + quantity;
            return drugDao.updateStock(id, newStock) > 0;
        }
        return false;
    }
}