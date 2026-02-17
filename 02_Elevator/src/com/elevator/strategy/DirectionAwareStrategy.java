package com.elevator.strategy;

import com.elevator.enums.Direction;
import com.elevator.utility.Elevator;

import java.util.List;

public class DirectionAwareStrategy implements SchedulingStrategy {

    @Override
    public Elevator selectElevator(List<Elevator> elevators, int floor, Direction direction) {

        Elevator best = null;
        int bestScore = Integer.MIN_VALUE;

        for (Elevator e : elevators) {
            int distance = Math.abs(e.getCurrentFloor() - floor);
            int score = -distance;

            if (e.getDirection() == direction) score += 50;
            if (e.isIdle()) score += 30;

            if (score > bestScore) {
                bestScore = score;
                best = e;
            }
//            System.out.println("Score for elevator " + e.getId() + " for going to floo");
        }
        return best;
    }
}
