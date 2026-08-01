package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.CheckUniqueNameWrapper;

public interface CheckUniqueNameService {
    CheckUniqueNameWrapper checkUniqueName(String name, String type);

    CheckUniqueNameWrapper checkUniqueNameUpdate(String id, String name, String type);
}
