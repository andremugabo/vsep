package com.auca.vsep.core.umugandaEvent.service;

import com.auca.vsep.core.umugandaEvent.model.UmugandaEvent;

import java.util.List;
import java.util.UUID;

public interface IUmugandaService {
    UmugandaEvent createUmuganda(UmugandaEvent theUmuganda);
    UmugandaEvent updateUmuganda(UmugandaEvent theUmuganda);
    UmugandaEvent deleteUmuganda(UUID id);
    List<UmugandaEvent> getAllUmugandaEvent();

}
