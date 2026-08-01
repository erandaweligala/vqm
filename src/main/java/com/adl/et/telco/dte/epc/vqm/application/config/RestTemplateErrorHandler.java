package com.adl.et.telco.dte.epc.vqm.application.config;


import com.adl.et.telco.dte.epc.vqm.application.exception.ApiResponseException;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.ResponseErrorHandler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class RestTemplateErrorHandler implements ResponseErrorHandler {

    @Override
    public boolean hasError(ClientHttpResponse httpResponse) throws IOException {

        return (httpResponse.getStatusCode().series() == HttpStatus.Series.CLIENT_ERROR
                || httpResponse.getStatusCode().series() == HttpStatus.Series.SERVER_ERROR);
    }

    @Override
    @SneakyThrows
    public void handleError(ClientHttpResponse httpResponse) throws IOException {

        if (httpResponse.getStatusCode()
                .series() == HttpStatus.Series.SERVER_ERROR || httpResponse.getStatusCode()
                .series() == HttpStatus.Series.CLIENT_ERROR) {

            String body = StreamUtils.copyToString(httpResponse.getBody(), StandardCharsets.UTF_8);

            throw new ApiResponseException(body,null, httpResponse.getStatusCode(), null);
        }
    }
}
