package com.elevator.strategy;

import com.elevator.enums.Direction;
import com.elevator.utility.Elevator;

import java.util.List;

public interface SchedulingStrategy {

    Elevator selectElevator(
            List<Elevator> elevators,
            int floor,
            Direction direction
    );
}
