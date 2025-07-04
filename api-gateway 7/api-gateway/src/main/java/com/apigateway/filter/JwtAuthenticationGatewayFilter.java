package com.apigateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.apigateway.util.JwtUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class JwtAuthenticationGatewayFilter extends AbstractGatewayFilterFactory<JwtAuthenticationGatewayFilter.Config> {

    @Autowired
    private JwtUtils jwtUtil;

    public JwtAuthenticationGatewayFilter() {
        super(Config.class);
    }

    public static class Config {}

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getPath().toString();
            
System.err.println(path);

if(path.matches("/api/evs/party/getall") || path.matches("/api/evs/election/getall"))
{
    return chain.filter(exchange);
}

				if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
					exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
					return exchange.getResponse().setComplete();
				}

				log.info("Autorization Headers present !");

				String token = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);

				if (token != null && token.startsWith("Bearer ")) {
					token = token.substring(7);
				}

				log.info("Authorization Header contains key : Bearer");
				log.info("Token : {}",token);
				

				try {
					
					Claims claims = jwtUtil.validateJwtToken(token);

					if (claims == null) {
						log.info("Claims are empty");
						exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
						return exchange.getResponse().setComplete();
					}

				}
				
				catch (ExpiredJwtException ex)
				{
					System.err.println("JWT Expired!!!!!");
					ApiResponse apiResponseForJwtExpire = new ApiResponse(HttpStatus.UNAUTHORIZED,"session expired, Login Again!");
					
					exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
					try {
						return exchange.getResponse().writeWith(Mono.just(exchange.getResponse().bufferFactory()
								.wrap(new ObjectMapper().writeValueAsBytes(apiResponseForJwtExpire))));
					} catch (JsonProcessingException e) {
						exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);

					}
		        }
				log.info("token validation success");
				log.info("FARWARGING REQUEST TO MICROSERVICE...");
            
            return chain.filter(exchange);
        };
    }
}


@Data
@NoArgsConstructor
@AllArgsConstructor
class ApiResponse{
	
	HttpStatus status;
	String message;
	
}