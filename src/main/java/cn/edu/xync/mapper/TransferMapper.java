package cn.edu.xync.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface TransferMapper {
    @Update("update account set money = money - #{money} where name = #{out}")
    void outMoney(@Param("out") String out, @Param("money") Integer money);
    @Update("update account set money = money + #{money} where name = #{in}")
    void inMoney(@Param("in") String in, @Param("money") Integer money);
}
