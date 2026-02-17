package com.elevator.observer;

import com.elevator.enums.Direction;
import com.elevator.enums.ElevatorState;

public interface ElevatorEventListener {

    void onElevatorStateChanged(
            int elevatorId,
            int floor,
            Direction direction,
            ElevatorState state
    );
}
