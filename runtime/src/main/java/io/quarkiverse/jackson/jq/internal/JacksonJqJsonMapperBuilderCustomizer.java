package io.quarkiverse.jackson.jq.internal;

import jakarta.inject.Singleton;

import io.quarkus.arc.Unremovable;
import io.quarkus.jackson.JsonMapperBuilderCustomizer;
import net.thisptr.jackson.jq.v2.json.impl.jackson3.JsonQueryJacksonModule;
import tools.jackson.databind.json.JsonMapper;

@Singleton
@Unremovable
public class JacksonJqJsonMapperBuilderCustomizer implements JsonMapperBuilderCustomizer {

    public void customize(JsonMapper.Builder builder) {
        builder.addModule(JsonQueryJacksonModule.getInstance());
    }
}
