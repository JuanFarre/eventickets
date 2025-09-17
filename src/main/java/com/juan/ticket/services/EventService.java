package com.juan.ticket.services;

import com.juan.ticket.domain.CreateEventRequest;
import com.juan.ticket.domain.entities.Event;

import java.util.UUID;

public interface EventService {

    Event createEvent(UUID organizerId, CreateEventRequest event);

}