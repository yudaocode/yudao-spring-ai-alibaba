/*
 * Copyright 2026-2027 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.cloud.ai.agent.nacos;

import java.util.Map;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Verifies provider options and observation metadata survive request customization.
 *
 * @author 芋道源码
 */
class ObservationMetadataDashScopeChatOptionsTest {

	@Test
	void preservesProviderOptionsAcrossCopiesAndMutation() {
		var original = DashScopeChatOptions.builder().model("qwen-test").temperature(0.6)
			.extraBody(Map.of("provider_setting", "kept")).build();
		var metadata = Map.of("promptKey", "fixture");
		var options = ObservationMetadataDashScopeChatOptions.from(original, metadata);
		var request = assertInstanceOf(ObservationMetadataDashScopeChatOptions.class,
				options.mutate().temperature(0.2).build());

		assertEquals("qwen-test", request.getModel());
		assertEquals(0.6, options.getTemperature());
		assertEquals(0.2, request.getTemperature());
		assertEquals(original.getExtraBody(), request.getExtraBody());
		assertEquals(metadata, request.getObservationMetadata());
		var copy = assertInstanceOf(ObservationMetadataDashScopeChatOptions.class, request.copy());
		copy.setObservationMetadata(Map.of("promptKey", "other"));
		assertEquals(metadata, request.getObservationMetadata());
	}

}
