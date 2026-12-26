package com.rb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rb.entity.Tourist;
import com.rb.error.TouristNotFoundException;
import com.rb.repository.ITouristRepository;

@Service("touristService")
public class TouristMgmtServiceImpl implements ITouristMgmtService {
	@Autowired
	private ITouristRepository touristRepo;

	@Override
	public String registerTourist(Tourist tourist) {
		int idVal = touristRepo.save(tourist).getTid();
		return "Tourist is registered with the idValue::" + idVal;
	}

	@Override
	public List<Tourist> showAllTourists() {
		List<Tourist> list = touristRepo.findAll();
		// list.sort((t1,t2)->t1.getTid().compareTo(t2.getTid()));
		list.sort((t1, t2) -> t1.getTname().compareTo(t2.getTname()));
		return list;
	}

	@Override
	public List<Tourist> showTouristsByBudgetRange(double start, double end) {
		return touristRepo.searchTouristsByBudgetRange(start, end);
	}

	// @Override
	public Tourist showTouristById(int id) throws TouristNotFoundException {
		return touristRepo.findById(id).orElseThrow(() -> new TouristNotFoundException(id + "Tourist is not found"));
	}

	@Override
	public String modifyTourist(Tourist tourist) {
		// find Tourist
		Optional<Tourist> opt = touristRepo.findById(tourist.getTid());
		if (opt.isPresent()) {
			touristRepo.save(tourist);
			return tourist.getTid() + "Tourist is updated";
		}
		return tourist.getTid() + "is not found for updation";
	}

	@Override
	public String modifyTouristBudgetById(int id, double hikePercentage) {
		   //find Tourist
		Optional<Tourist> opt = touristRepo.findById(id);
		if(opt.isPresent()) {
			//get Tourist object
			Tourist tourist = opt.get();
			tourist.setBudget(tourist.getBudget()+tourist.getBudget()*hikePercentage/100.0f);
			touristRepo.save(tourist);
			return id+"tourist budget is updated";
		}
		return id+"tourist is not found";
	}

	@Override
	public String removeTouristById(int id) {
		//find Tourist
		  Optional<Tourist> opt = touristRepo.findById(id);
		  if(opt.isPresent()) {
			  touristRepo.deleteById(id);
			  return id+" tourist is found and deleted";
		  }
		return id+"tourist is not found";
	}
	
	@Override
	public String removeTouristsByPackageType(String type) {
		//use repo
			int count =		touristRepo.deleteTouristsByPackageType(type);
				return count+"no. of tourist are removed";
		}

}
