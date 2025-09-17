package com.juan.ticket.services.imp;

import com.juan.ticket.domain.CreateEventRequest;
import com.juan.ticket.domain.entities.Event;
import com.juan.ticket.domain.entities.TicketType;
import com.juan.ticket.domain.entities.User;
import com.juan.ticket.exceptions.UserNotFoundException;
import com.juan.ticket.repository.EventRepository;
import com.juan.ticket.repository.UserRepository;
import com.juan.ticket.services.EventService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.control.MappingControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


    @Service
    @RequiredArgsConstructor
    public class EventServiceImpl implements EventService {

        private final UserRepository userRepository;
        private final EventRepository eventRepository;

        @Override
        public Event createEvent(UUID organizerId, CreateEventRequest event) {

            User organizer = userRepository.findById(organizerId)
                    .orElseThrow(() -> new UserNotFoundException(
                            String.format("User with id %s not found", organizerId))
                    );

            List<TicketType> ticketTypes = event.getTicketTypes().stream().map(
                    ticketType -> {
                        TicketType ticketTypeToCreate = new TicketType();
                        ticketTypeToCreate.setName(ticketType.getName());
                        ticketTypeToCreate.setPrice(ticketType.getPrice());
                        ticketTypeToCreate.setDescription(ticketType.getDescription());
                        ticketTypeToCreate.setTotalAvailable(ticketType.getTotalAvailable());
                        return ticketTypeToCreate;
                    }).toList();


            Event eventToCreate = new Event();
            eventToCreate.setName(event.getName());
            eventToCreate.setStart(event.getStart());
            eventToCreate.setEnd(event.getEnd());
            eventToCreate.setVenue(event.getVenue());
            eventToCreate.setSaleStart(event.getSalesStart());
            eventToCreate.setSalesEnd(event.getSalesEnd());
            eventToCreate.setStatus(event.getStatus());
            eventToCreate.setOrganizer(organizer);
            eventToCreate.setTicketTypes(ticketTypes);

            return eventRepository.save(eventToCreate);
        }
    }
