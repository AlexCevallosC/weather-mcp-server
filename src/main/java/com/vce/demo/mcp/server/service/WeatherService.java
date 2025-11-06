package com.vce.demo.mcp.server.service;

import com.vce.demo.mcp.server.model.WeatherResponse;
import com.vce.demo.mcp.server.tool.WeatherTool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

	private final String weatherEndpoint;

	public WeatherService(@Value("${custom.weather.endpoint}") String weatherEndpoint) {
		this.weatherEndpoint = weatherEndpoint;
	}

	public WeatherResponse getForecastByLatitudeAndLongitude(double latitude, double longitude) {
		return RestClient.create()
				.get()
				.uri(weatherEndpoint, latitude, longitude)
				.retrieve()
				.body(WeatherResponse .class);
	}
}
