package com.itheima.mapper;

import com.itheima.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
//    /**
//     * 查询总记录数
//     */
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id ")
//    Long count();
//
//    /**
//     * 查询所有的员工及其对应的部门名称
//     */
//    @Select("select e.*, d.name deptName from emp as e left join dept as d on e.dept_id = d.id limit #{start}, #{pageSize}")
//    List<Emp> list(Integer start , Integer pageSize);
    /**
     * 查询所有的员工及其对应的部门名称
     */
    List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getinf(Integer id);
}
