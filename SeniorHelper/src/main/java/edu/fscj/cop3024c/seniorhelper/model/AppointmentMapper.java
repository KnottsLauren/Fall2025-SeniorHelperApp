package edu.fscj.cop3024c.seniorhelper.model;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;

public final class AppointmentMapper {
    private AppointmentMapper() {}

    public static AppointmentDto toDto(Appointment a) {
        if (a == null) return null;
        Integer seniorId = (a.getSenior() != null ? a.getSenior().getId() : null);
        return new AppointmentDto(
                a.getId(),
                a.getTitle(),
                a.getNotes(),
                a.getStart(),
                a.getEnd(),
                a.getLocation(),
                seniorId
        );
    }

    /** Map a DTO to an Appointment entity  */
    public static Appointment toEntity(AppointmentDto dto) {
        if (dto == null) return null;
        Appointment a = new Appointment();
        a.setTitle(dto.getTitle());
        a.setNotes(dto.getNotes());
        a.setStart(dto.getStart());
        a.setEnd(dto.getEnd());
        a.setLocation(dto.getLocation());
        return a;
    }

    /** Copy DTO fields into an existing entity  */
    public static void copyInto(AppointmentDto dto, Appointment target) {
        target.setTitle(dto.getTitle());
        target.setNotes(dto.getNotes());
        target.setStart(dto.getStart());
        target.setEnd(dto.getEnd());
        target.setLocation(dto.getLocation());
    }
}
