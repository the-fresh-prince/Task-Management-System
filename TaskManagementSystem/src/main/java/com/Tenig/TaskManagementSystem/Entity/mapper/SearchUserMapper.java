package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.SearchUserDTO;

public class SearchUserMapper {

    public static SearchUserDTO dto(User user){
        SearchUserDTO searchUserDTO = new SearchUserDTO();
        searchUserDTO.setId(user.getId());
        searchUserDTO.setNationalId(user.getNationalID());
        searchUserDTO.setName(user.getName());
        return searchUserDTO;
    }
}
