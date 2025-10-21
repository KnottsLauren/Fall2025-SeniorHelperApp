package edu.fscj.cop3024c.seniorhelper.model;

public record CareLinkDto(Integer id, UserSlimDto caretaker, UserSlimDto senior) {}