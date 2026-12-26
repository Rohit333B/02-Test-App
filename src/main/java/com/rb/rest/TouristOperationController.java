package com.rb.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rb.entity.Tourist;
import com.rb.service.ITouristMgmtService;

@RestController
@RequestMapping("/tourist-api")
public class TouristOperationController {

	@Autowired
	private ITouristMgmtService touristService;

	@PostMapping("/save")
	public ResponseEntity<String> saveTourist(@RequestBody Tourist tourist) {
		try {
			String resultMsg = touristService.registerTourist(tourist);
			return new ResponseEntity<String>(resultMsg, HttpStatus.CREATED);
		} catch (Exception e) {
//			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR); //500 error
			return new ResponseEntity<String>("problem in tourist enrollonment", HttpStatus.INTERNAL_SERVER_ERROR); //500 error
		}
	}
	
	@GetMapping("/report")
	//used ? as return type bcz: in try and catch we have two different return types.
	public ResponseEntity<?> saveReport() {
		try {
			List<Tourist> list = touristService.showAllTourists();
			return new ResponseEntity<List<Tourist>>(list, HttpStatus.OK); //500 error
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR); //500 error
		}
	}

	@GetMapping("/report/{start}/{end}")
	public ResponseEntity<?> showReportByBudget(@PathVariable double start, @PathVariable double end) {
		try {
			List<Tourist> list = touristService.showTouristsByBudgetRange(start, end);

			return new ResponseEntity<List<Tourist>>(list, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/find/{id}")
	public ResponseEntity<?> displayTouristById(@PathVariable Integer id) {
		try {
			//use service
			Tourist tourist = touristService.showTouristById(id);
			return new ResponseEntity<Tourist>(tourist, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateTourist(@RequestBody Tourist tourist) {
		try {
			//use service
			String msg = touristService.modifyTourist(tourist);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PatchMapping("/pupdate/{id}/{percentage}")
	public ResponseEntity<String> updateTouristBudget(@PathVariable int id, @PathVariable double percentage) {
		try {
			//use service
			String msg = touristService.modifyTouristBudgetById(id, percentage);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteTouristById(@PathVariable int id) {
		try {
			//use service
			String msg = touristService.removeTouristById(id);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/remove/{type}")
	public ResponseEntity<String> deleteTouristById(@PathVariable String type) {
		try {
			//use service
			String msg = touristService.removeTouristsByPackageType(type);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	
	
	
	
	
	
	

}
