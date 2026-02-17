package com.elevator.command;

import com.elevator.controller.ElevatorSystemManager;

public class InternalRequestCommand implements ElevatorCommand {

    private final int elevatorId;
    private final int floor;

    public InternalRequestCommand(int elevatorId, int floor) {
        this.elevatorId = elevatorId;
        this.floor = floor;
    }

    @Override
    public void execute() {
        ElevatorSystemManager.getInstance()
                .processInternalRequest(elevatorId, floor);
    }

    @Override
    public int getRequestFloor() {
        return floor;
    }
}
