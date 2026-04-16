package com.campus.device.config;

import com.campus.device.entity.Fault;
import com.campus.device.enums.FaultStatus;
import com.campus.device.repository.FaultRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ArchiveScheduler {

    private final FaultRepository faultRepository;

    public ArchiveScheduler(FaultRepository faultRepository) {
        this.faultRepository = faultRepository;
    }

    @Scheduled(cron = "0 0 2 * * ?")
    @Transactional
    public void archiveResolvedFaults() {
        List<Fault> resolved = faultRepository.findByStatus(FaultStatus.RESOLVED);
        LocalDateTime threshold = LocalDateTime.now().minusDays(30);
        for (Fault fault : resolved) {
            if (fault.getUpdatedAt() != null && fault.getUpdatedAt().isBefore(threshold)) {
                fault.setStatus(FaultStatus.ARCHIVED);
            }
        }
    }
}
