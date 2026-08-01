package com.adl.et.telco.dte.epc.vqm.application.config;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RestTemplateConfig {
    @Value("${rest.timeout.connection}")
    int connectTimeout;
    @Value("${rest.timeout.request}")
    int connectionRequestTimeout;
    @Value("${rest.socket.timeout}")
    int socketTimeout;
    @Value("${rest.pool.maxTotal:500}")
    int maxTotal;
    @Value("${rest.pool.defaultMax}")
    int defaultMaxPerRoute;
    @Value("${rest.pool.validateAfterInactivity:300}")
    int validateAfterInactivity;
    @Value("${rest.retry.enableHandler:true}")
    boolean enableHandler;
    @Bean
    public PoolingHttpClientConnectionManager poolingHttpClientConnectionManager() {
        PoolingHttpClientConnectionManager result = new PoolingHttpClientConnectionManager();
        result.setMaxTotal(maxTotal);
        result.setDefaultMaxPerRoute(defaultMaxPerRoute);
        result.setValidateAfterInactivity(validateAfterInactivity);
        return result;
    }
    @Bean
    public RequestConfig requestConfig() {
        return RequestConfig.custom()
                .setConnectionRequestTimeout(connectionRequestTimeout)
                .setConnectTimeout(connectTimeout)
                .setSocketTimeout(socketTimeout)
                .setStaleConnectionCheckEnabled(true)
                .build();
    }
    @Bean
    public CloseableHttpClient httpClient(PoolingHttpClientConnectionManager poolingHttpClientConnectionManager,
                                          RequestConfig requestConfig) {
        final HttpClientBuilder httpClientBuilder = HttpClientBuilder.create()
                .setConnectionManager(poolingHttpClientConnectionManager).setDefaultRequestConfig(requestConfig);
        if (enableHandler) {
            httpClientBuilder.setRetryHandler((exception, executionCount, context) -> {
                if (executionCount > 3) {
                    return false;
                }
                return exception instanceof org.apache.http.NoHttpResponseException;
            });
        }
        return httpClientBuilder.build();
    }

}