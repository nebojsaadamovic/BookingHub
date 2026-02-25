package com.fortress.BookingHub;

import com.fortress.BookingHub.repository.ApartmentUnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@EnableScheduling
public class BookingHubApplication {

	@Autowired
	private ApartmentUnitRepository apartmenRepo;

	public static void main(String[] args) {
		SpringApplication.run(BookingHubApplication.class, args);

	}

//	@PostConstruct
//	public void initData() {
//		ApartmentUnit unit = new ApartmentUnit();
//		unit.setId(UUID.randomUUID());
//		unit.setName("Visnja");
//		unit.setPricePerNight(new BigDecimal("120"));
//		unit.setMaxGuests(2);
//		apartmenRepo.save(unit);
//	}
}
