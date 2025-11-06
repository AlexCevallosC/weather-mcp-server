package com.vce.demo.mcp.server.tool;

import com.vce.demo.mcp.server.model.WeatherResponse;
import com.vce.demo.mcp.server.service.WeatherService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Component
public class WeatherTool {

	private static final Logger LOG = LogManager.getLogger(WeatherTool.class);

	private final WeatherService weatherService;

	public WeatherTool(WeatherService weatherService) {
		this.weatherService = weatherService;
	}

	@McpTool(name = "weather-get-temperature",
			description = "Get the temperature (in celsius) for a specific location")
	public WeatherResponse getTemperature(
			@McpToolParam(description = "The location latitude") double latitude,
			@McpToolParam(description = "The location longitude") double longitude) {
		LOG.info("Se obtendrá la temperatura en celcius de {} , {}",latitude, longitude);
		WeatherResponse weatherResponse = weatherService.getForecastByLatitudeAndLongitude(latitude, longitude);
		LOG.info("La temperatura en {} , {} es de {}º grados celcius",
				latitude, longitude, weatherResponse.current().temperature_2m());
		return weatherResponse;
	}
}
