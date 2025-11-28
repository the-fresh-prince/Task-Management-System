package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.dto.SearchClientDto;

public class SearchClientMapper{
    public static SearchClientDto toDto(Client client) {

        SearchClientDto dto = new SearchClientDto();
        dto.setId(client.getId());
        dto.setCompanyName(client.getCompanyName());
        return dto;
    }
}
