package com.scottiepowell.menagarium.animal;
import java.util.Objects;
public record Movement(int legCount, String pace, MotionType motionType, String description) { public Movement { if (legCount < 0) throw new IllegalArgumentException("legCount must not be negative"); pace=Objects.requireNonNull(pace,"pace is required"); motionType=Objects.requireNonNull(motionType,"motionType is required"); description=Objects.requireNonNull(description,"description is required"); } }
