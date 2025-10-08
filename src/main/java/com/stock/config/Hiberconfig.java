package com.stock.config;

import org.hibernate.boot.MetadataBuilder;
import org.hibernate.boot.spi.MetadataBuilderContributor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Hiberconfig {

    @Bean
    public MetadataBuilderContributor metadataBuilderContributor() {
        return new CustomMetadataBuilderContributor();
    }

    public static class CustomMetadataBuilderContributor implements MetadataBuilderContributor {
        @Override
        public void contribute(MetadataBuilder metadataBuilder) {
            // Your type registration logic if needed
        }
    }
}