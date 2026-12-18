package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.api.response.WeatherResposnse;
import net.engineeringdigest.journalApp.cache.AppCache;
import net.engineeringdigest.journalApp.constants.Placeholders;
import net.engineeringdigest.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${weather.api.key}")
    private String apiKey;

    @Autowired
    private RedisService redisService;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    public WeatherResposnse getWeather(String city){
        WeatherResposnse weatherResposnse = redisService.get("weather_of_" + city, WeatherResposnse.class);
        if (weatherResposnse!=null){
            return weatherResposnse;
        }else {
//                                     2nd appCache hashmap hai jisme updated key and value hai
            String finalAPI = appCache.appCache.get(AppCache.keys.WEATHER_API.toString()).replace(Placeholders.CITY, city).replace(Placeholders.API_KEY, apiKey);
            ResponseEntity<WeatherResposnse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WeatherResposnse.class);
            WeatherResposnse body = response.getBody();
            if (body !=null){
                redisService.set("weather_of_"+city, body, 300l);
            }
            return body;
        }
    }
}
