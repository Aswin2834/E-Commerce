package com.example.Auth_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
public class LoginResponse 
{
	  private String accessToken;

	    private String username;

	    private String role;

		public LoginResponse(String accessToken, String username, String role) {
			super();
			this.accessToken = accessToken;
			this.username = username;
			this.role = role;
		}

	
    
}
