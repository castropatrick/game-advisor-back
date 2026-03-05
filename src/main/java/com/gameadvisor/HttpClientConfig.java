package com.gameadvisor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(RawgService.class)
public class HttpClientConfig {
}