package com.makliftsan.pdi.service;

import com.makliftsan.pdi.entity.Machine;

import java.util.List;

public interface MachineService {

    Machine createMachine(Machine machine);

    List<Machine> getAllMachines();

    Machine getMachineById(String id);

}