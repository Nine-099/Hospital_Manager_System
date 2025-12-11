package com.dao;

/*药品数据访问类
 * 1.查询所有药品
 * 2.通过id查询药品
 * 3.添加药品
 * 4.更新药品信息
 * 5.删除药品
 * 6.更新药品库存
 */

import com.entity.Drug;
import com.util.JDBCUtil;
import java.util.List;

public class DrugDao {
    //查询所有药品
    public List<Drug> findAll() {
        String sql = "select * from drug";
        return JDBCUtil.executeQuery(sql, Drug.class);
    }

    //通过id查询药品
    public Drug findById(int id) {
        String sql = "select * from drug where id=?";
        List<Drug> drugs = JDBCUtil.executeQuery(sql, Drug.class, id);
        return drugs.isEmpty() ? null : drugs.get(0);
    }

    //添加药品
    public int add(Drug drug) {
        String sql = "insert into drug(name, stock, price) values(?, ?, ?)";
        return JDBCUtil.executeUpdate(sql, drug.getName(), drug.getStock(), drug.getPrice());
    }

    //更新药品信息
    public int update(Drug drug) {
        String sql = "update drug set name=?, stock=?, price=? where id=?";
        return JDBCUtil.executeUpdate(sql, drug.getName(), drug.getStock(), drug.getPrice(), drug.getId());
    }

    //删除药品
    public int delete(int id) {
        String sql = "delete from drug where id=?";
        return JDBCUtil.executeUpdate(sql, id);
    }

    //更新药品库存
    public int updateStock(int id, int stock) {
        String sql = "update drug set stock=? where id=?";
        return JDBCUtil.executeUpdate(sql, stock, id);
    }
}