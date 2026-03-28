package org.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.pojo.Reservation;

@Mapper
public interface ReservationMapper {
    //添加预约信息
    @Insert("INSERT INTO reservation(name, gender, phone, communication_time, province, estimated_score) " +
            "VALUES(#{name}, #{gender}, #{phone}, #{communicationTime}, #{province}, #{estimatedScore})")
    void insert(Reservation reservation);

    //根据手机号查询信息
    @Select("SELECT * FROM reservation WHERE phone = #{phone}")
    Reservation findByPhone(String phone);
}
