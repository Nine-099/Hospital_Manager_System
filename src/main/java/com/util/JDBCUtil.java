package com.util;

/*数据库操作工具类
 * 1.建立数据库连接
 * 2.执行查询操作
 * 3.执行更新操作
 * 4.释放数据库资源
 */

import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.lang.reflect.Field;

public class JDBCUtil {
    private static String url="jdbc:mysql://localhost:3306/medical_system";
    private static String user="root";
    private static String password="123456";
    private static Connection conn=null;
    private static PreparedStatement ps=null;
    private static ResultSet rs=null;

    //建立数据库连接
    public static Connection getConnection() {
        try {
            //加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            //建立连接
            conn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException ex) {
            System.out.println("MySql驱动加载失败：");
            ex.printStackTrace();
        } catch(SQLException ex){
            System.out.println("数据库连接失败：");
            ex.printStackTrace();
        }
        return conn;
    }

    //执行查询操作（使用反射，返回List<T>）
    public static <T> List<T> executeQuery(String sql, Class<T> clazz, Object... params){
        List<T> results = new ArrayList<>();
        try{
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            System.out.println("*执行查询：");
            System.out.println("sql：" + sql);
            if(params != null){
                for(int i = 0; i < params.length; i++){
                    ps.setObject(i+1, params[i]);
                    System.out.println("参数：" + params[i]);
                }
            }
            rs = ps.executeQuery();
            //获取元数据
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            //遍历结果集
            while(rs.next()){
                try{
                    //实例化对象
                    T instance = clazz.getDeclaredConstructor().newInstance();
                    //字段赋值
                    for(int i = 1; i <= columnCount; i++){
                        String columnName = metaData.getColumnLabel(i);
                        Object value;
                        try{
                            //获取类中对应的字段
                            Field field = clazz.getDeclaredField(columnName);
                            field.setAccessible(true);
                            if(field.getType() == String.class){
                                value = rs.getString(columnName);
                            }else{
                                value = rs.getObject(columnName);
                            }
                            //设置实体对象该字段的值
                            field.set(instance, value);
                        }catch (NoSuchFieldException ex){
                            System.out.println("字段不存在：" + columnName);
                        }
                    }
                    //添加到结果列表
                    results.add(instance);
                }catch(Exception ex){
                    System.out.println("创建实例失败：");
                    ex.printStackTrace();
                }
            }
        }catch (SQLException ex) {
            System.out.println("数据库执行查询失败：");
            ex.printStackTrace();
        }finally{
            JDBCUtil.release(conn, ps, rs);
        }
        return results;
    }

    //执行更新操作
    public static int executeUpdate(String sql, Object... params){
        try{
            conn = JDBCUtil.getConnection();
            ps = conn.prepareStatement(sql);
            if(params != null){
                for(int i = 0; i < params.length; i++){
                    ps.setObject(i+1, params[i]);
                }
            }
            return ps.executeUpdate();
        }catch(SQLException ex){
            System.out.println("数据库执行更新失败：");
            ex.printStackTrace();
            return -1;
        }finally{
            JDBCUtil.release(conn, ps, rs);
        }
    }

    //释放数据库资源
    public static void release(Connection conn, PreparedStatement ps, ResultSet rs){
        try{
            if(conn!=null) conn.close();
            if(ps!=null) ps.close();
            if(rs!=null) rs.close();
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}
