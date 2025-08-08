package de.ostfale.qk;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Path("/events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EventResource {

    @GET
    public List<Event> listAll() {
        return Event.listAll();
    }

    @POST
    @Transactional
    public Event create(Event event) {
        event.persist();
        return event;
    }

    /**
     * The user sends a X-Timezone header (e.g., Europe/Paris). The server converts the stored UTC timestamp
     * to that zone before returning it.
     *
     * @param timezone send by the client
     * @return list of events with converted timestamps
     */

    @GET
    @Path("/local")
    public List<Event> listAllInTimezone(@HeaderParam("X-Timezone") String timezone) {
        List<Event> events = Event.listAll();

        if (timezone == null || timezone.isEmpty()) {
            return events; // Default to UTC
        }

        ZoneId zoneId = ZoneId.of(timezone);

        return events.stream()
                .peek(event -> {
                    ZonedDateTime zonedDateTime = event.eventTimestamp.atZoneSameInstant(zoneId);
                    event.eventTimestamp = zonedDateTime.toOffsetDateTime();
                })
                .collect(Collectors.toList());
    }
}
