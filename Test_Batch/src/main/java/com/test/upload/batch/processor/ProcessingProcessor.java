package com.test.upload.batch.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;

import io.micrometer.core.instrument.util.StringUtils;

public class ProcessingProcessor implements ItemProcessor<String, String> {
	
	private static final Logger logger = LoggerFactory.getLogger(ProcessingProcessor.class);

	@Override
	public String process(String patient) throws Exception {

		if(StringUtils.isNotBlank(patient)) {
			
			logger.info("During processing, the patient is processing which is read from Kafka: {}", patient);
			return patient + "_Processed";
			
		}
		else
			logger.info("During processing, no patient read from Kafka");
		
		return patient;
		
	}

}
