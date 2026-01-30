package com.fortress.BookingHub.repository;

import com.fortress.BookingHub.entity.ChannelSync;
import com.fortress.BookingHub.entity.enumpackage.SyncProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChannelSyncRepository
        extends JpaRepository<ChannelSync, UUID> {

    // opcionalno: pronađi po jedinici
    List<ChannelSync> findByUnitId(UUID unitId);

    List<ChannelSync> findByProvider(SyncProvider provider);

}
