package com.makliftsan.pdi.repository;

import com.makliftsan.pdi.entity.Machine;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachineRepository extends MongoRepository<Machine, String> {

    Machine findByMachineCode(String machineCode);

}
