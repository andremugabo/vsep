package com.auca.vsep.core.umugandaEvent.service;

import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;
import com.auca.vsep.core.umugandaEvent.repository.IUmugandaEventRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UmugandaServiceImpl implements IUmugandaService {

    private final IUmugandaEventRepository umuganaEvent;

    @Override
    public UmugandaEvent createUmuganda(UmugandaEvent theUmuganda) {
        return umuganaEvent.save(theUmuganda);
    }

    @Override
    public UmugandaEvent updateUmuganda(UmugandaEvent theUmuganda) {
        Optional<UmugandaEvent> optionalEvent = umuganaEvent.findById(theUmuganda.getId());
        if (optionalEvent.isPresent()) {
            UmugandaEvent existing = optionalEvent.get();
            existing.setDescription(theUmuganda.getDescription());
            existing.setLocation(theUmuganda.getLocation());
            existing.setDate(theUmuganda.getDate());
            existing.setActive(Boolean.FALSE);
            return umuganaEvent.save(existing);
        }
        return null;
    }

    @Transactional
    @Override
    public UmugandaEvent deleteUmuganda(UUID id) {
        Optional<UmugandaEvent> optionalEvent = umuganaEvent.findById(id);
        if (optionalEvent.isPresent()) {
            UmugandaEvent existing = optionalEvent.get();
            existing.setActive(Boolean.TRUE);
            return umuganaEvent.save(existing);
        }
        return null;
    }

    @Override
    public List<UmugandaEvent> getAllUmugandaEvent() {
        return umuganaEvent.findAll();
    }


}
