package com.rb.service;

import java.util.List;

import com.rb.entity.Tourist;
import com.rb.error.TouristNotFoundException;

public interface ITouristMgmtService {
	
	public String registerTourist(Tourist tourist);
	public List<Tourist> showAllTourists();
	public List<Tourist> showTouristsByBudgetRange(double start, double end);
	public Tourist showTouristById(int id)throws TouristNotFoundException; //Custom Exception.
	public String modifyTourist(Tourist tourist);
	public String modifyTouristBudgetById(int id, double hikePercentage);
	public String removeTouristById(int id);
	public String removeTouristsByPackageType(String type);
	




}
