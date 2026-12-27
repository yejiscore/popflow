package com.popflow.popflow.global.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI popflowOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PopFlow API")
                        .description("""
                                팝업스토어 예약 시스템 PopFlow의 API 문서입니다.

                                사용자, 스토어, 예약 및 이벤트 처리 기능을 제공합니다.
                                """)
                        .version("1.0.0"));
    }
}