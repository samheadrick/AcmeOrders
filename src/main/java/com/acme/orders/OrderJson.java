package com.acme.orders;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

public class OrderJson {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static Map<?, ?> parse(String json) throws Exception {
        return MAPPER.readValue(json, Map.class);
    }
}
