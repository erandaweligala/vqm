package com.adl.et.telco.dte.epc.vqm.application.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonInclude;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
@JsonInclude(JsonInclude.Include. NON_NULL)
public class ErrorField {
    private String code;
    @Nullable
    private String field;
    private String message;

    public String codeAndMsg(){
        return code.concat("::").concat(message);
    }
}
