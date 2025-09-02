package com.fatmatrukyilmaz.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatmatrukyilmaz.configuration.DataSource;
import com.fatmatrukyilmaz.configuration.GlobalProperties;
import com.fatmatrukyilmaz.configuration.Serve;

@RestController
@RequestMapping("rest/api/property")
public class PropertySourceController {
	@Autowired
	private GlobalProperties globalProperties;
	
	@GetMapping("/datasource")
	public DataSource getDataSource() {
	
		return null;
		
	}
	@GetMapping(value = "/getServes")
	public List<Serve> getServes(){
		return globalProperties.getServers();
	}
	
	
}
