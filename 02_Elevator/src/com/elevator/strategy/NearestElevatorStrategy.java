package com.elevator.strategy;

import com.elevator.enums.Direction;
import com.elevator.utility.Elevator;

import java.util.List;

public class NearestElevatorStrategy implements SchedulingStrategy {

    @Override
    public Elevator selectElevator(
            List<Elevator> elevators,
            int floor,
            Direction direction) {

        Elevator best = null;
        int minDist = Integer.MAX_VALUE;

        for (Elevator e : elevators) {
            int dist = Math.abs(e.getCurrentFloor() - floor);
            if (dist < minDist) {
                minDist = dist;
                best = e;
            }
        }

        return best;
    }
}
