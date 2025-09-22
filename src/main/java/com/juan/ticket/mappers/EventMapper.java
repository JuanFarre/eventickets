package com.juan.ticket.mappers;

import com.juan.ticket.domain.CreateEventRequest;
import com.juan.ticket.domain.CreateTicketTypeRequest;
import com.juan.ticket.domain.dtos.CreateEventRequestDTO;
import com.juan.ticket.domain.dtos.CreateEventResponseDTO;
import com.juan.ticket.domain.dtos.CreateTicketTypeResponseDTO;
import com.juan.ticket.domain.entities.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeResponseDTO dto);

    CreateEventRequest fromDto(CreateEventRequestDTO dto);

    CreateEventResponseDTO toDto(Event event);



}
