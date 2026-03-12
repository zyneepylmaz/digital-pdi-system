package com.makliftsan.pdi.entity;

import com.makliftsan.pdi.enums.MachineStatus;
import com.makliftsan.pdi.enums.PriorityLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "machines")
public class Machine {

    @Id
    private String id;

    private String machineCode;

    private String model;

    private String customer;

    private String location;

    private String salesType;

    private LocalDate shipmentDate;

    private MachineStatus status;

    private PriorityLevel priorityLevel;

    private Integer priorityScore;

}