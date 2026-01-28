package it.eliasmiloud.services;

import java.util.ArrayList;

import it.eliasmiloud.constants.MessageConstant;
import it.eliasmiloud.exeptions.DatabaseExecption;
import it.eliasmiloud.exeptions.EmptyResultException;
import it.eliasmiloud.exeptions.RecordNotFoundExeptions;
import it.eliasmiloud.models.Mission;
import it.eliasmiloud.repositories.MissionRepository;

public class MissionService {

	private MissionRepository missionRepository = new MissionRepository();
	public ArrayList<Mission> getMissions() throws EmptyResultException, DatabaseExecption
	{
		
		
		ArrayList<Mission> missions = this.missionRepository.findAll();
		
		if(missions.isEmpty())
		{
			throw new EmptyResultException(MessageConstant.EMPTY_RESULT);
		}
		
		return missions;
	}
	
	public void deleteById(int id) throws RecordNotFoundExeptions, DatabaseExecption {
		int affectedRows = this.missionRepository.deleteById(id);
		this.checkIdexists(affectedRows, id);
	}
	
	public void insert(String name) throws DatabaseExecption  {
		this.missionRepository.insert(name);
	
	}
	public void update(String name, int id) throws RecordNotFoundExeptions, DatabaseExecption {
		int affectedRows = this.missionRepository.update(name, id);
		this.checkIdexists(affectedRows, id);
	}
	
	private void checkIdexists(int affectedRows, int id) throws RecordNotFoundExeptions {
		if (affectedRows == 0) {
			throw new RecordNotFoundExeptions(String.format(MessageConstant.RECORD_NOT_FOUND, id));
		}
	}
}