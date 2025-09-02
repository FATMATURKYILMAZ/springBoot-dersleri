package com.fatmatrukyilmaz.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatmatrukyilmaz.dto.DtoHome;
import com.fatmatrukyilmaz.dto.DtoRoom;
import com.fatmatrukyilmaz.entities.Home;
import com.fatmatrukyilmaz.entities.Room;
import com.fatmatrukyilmaz.repository.HomeRepository;
import com.fatmatrukyilmaz.services.IHomeService;

@Service
public class HomeServiceImpl implements IHomeService {
	@Autowired
	private HomeRepository homeRepository;
	@Override
	public DtoHome findHomeById(Long id) {
		DtoHome dtoHome=new DtoHome();
		Optional<Home> optional=homeRepository.findById(id);
		if(optional.isEmpty()) {
			return null;
		}
		Home dbhome=optional.get();
		List<Room> dbRooms=optional.get().getRoom();
		BeanUtils.copyProperties(dbhome, dtoHome);
		if(dbRooms!=null && !dbRooms.isEmpty()) {
			for(Room room:dbRooms) {
				DtoRoom dtoRoom=new DtoRoom();
				BeanUtils.copyProperties(room, dtoRoom);
				dtoHome.getRooms().add(dtoRoom);
			}
		}
		return dtoHome;
	}
	
}
