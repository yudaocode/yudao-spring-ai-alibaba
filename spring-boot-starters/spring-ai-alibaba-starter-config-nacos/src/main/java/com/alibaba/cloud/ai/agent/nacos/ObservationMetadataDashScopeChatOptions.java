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

import java.util.HashMap;
import java.util.Map;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import com.alibaba.cloud.ai.observation.model.ObservationMetadataAwareOptions;
import org.springframework.beans.BeanUtils;

final class ObservationMetadataDashScopeChatOptions extends DashScopeChatOptions
		implements ObservationMetadataAwareOptions {

	private Map<String, String> observationMetadata;

	private ObservationMetadataDashScopeChatOptions(DashScopeChatOptions options,
			Map<String, String> observationMetadata) {
		BeanUtils.copyProperties(options, this, DashScopeChatOptions.class);
		this.observationMetadata = observationMetadata;
	}

	static ObservationMetadataDashScopeChatOptions from(DashScopeChatOptions options,
			Map<String, String> observationMetadata) {
		return new ObservationMetadataDashScopeChatOptions(options, copyMetadata(observationMetadata));
	}

	@Override
	public Map<String, String> getObservationMetadata() {
		return this.observationMetadata;
	}

	@Override
	public void setObservationMetadata(Map<String, String> observationMetadata) {
		this.observationMetadata = copyMetadata(observationMetadata);
	}

	@Override
	public DashScopeChatOptions copy() {
		return from(this, this.observationMetadata);
	}

	@Override
	public Builder mutate() {
		return new Builder(this, this.observationMetadata);
	}

	private static Map<String, String> copyMetadata(Map<String, String> source) {
		return source != null ? new HashMap<>(source) : new HashMap<>();
	}

	static final class Builder extends DashScopeChatOptionsBuilder {

		private final Map<String, String> observationMetadata;

		private Builder(DashScopeChatOptions options, Map<String, String> observationMetadata) {
			super(DashScopeChatOptions.fromOptions(options));
			this.observationMetadata = observationMetadata;
		}

		@Override
		public Builder clone() {
			return build().mutate();
		}

		@Override
		public ObservationMetadataDashScopeChatOptions build() {
			return new ObservationMetadataDashScopeChatOptions(super.build(), this.observationMetadata);
		}

	}

}
