package com.psm.boot.mdm.service;

import com.psm.boot.mdm.mapper.EquipmentMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EquipmentOperationTimeSchedulerService {

    private final EquipmentMapper equipmentMapper;

    public EquipmentOperationTimeSchedulerService(EquipmentMapper equipmentMapper) {
        this.equipmentMapper = equipmentMapper;
    }

    @Scheduled(cron = "0 5 0 * * *", zone = "Asia/Seoul")
    public void updateEquipmentOperationBatch() throws Exception {
        equipmentMapper.updateEquipmentOperationBatch();
    }
}
