package com.nisum.user.mapper;

import com.nisum.user.controller.dto.PhoneDTO;
import com.nisum.user.model.Phone;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PhoneMapper {
     Phone mapTo(PhoneDTO phoneDTO);
}
