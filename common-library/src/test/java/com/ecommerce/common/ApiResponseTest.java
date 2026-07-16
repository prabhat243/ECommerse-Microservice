package com.ecommerce.common;

import com.ecommerce.common.api.ApiResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    void successCreatesStandardResponseEnvelope() {
        ApiResponse<String> response = ApiResponse.success("created", "resource-id");

        assertThat(response.success()).isTrue();
        assertThat(response.message()).isEqualTo("created");
        assertThat(response.data()).isEqualTo("resource-id");
        assertThat(response.timestamp()).isNotNull();
    }
}
