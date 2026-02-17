package com.elevator.command;

import com.elevator.controller.ElevatorSystemManager;
import com.elevator.enums.Direction;

public class ExternalRequestCommand implements ElevatorCommand {

    private final int floor;
    private final Direction direction;

    public ExternalRequestCommand(int floor, Direction direction) {
        this.floor = floor;
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }

    @Override
    public void execute() {
        ElevatorSystemManager.getInstance()
                .processExternalRequest(floor, direction);
    }

    @Override
    public int getRequestFloor() {
        return floor;
    }
}
