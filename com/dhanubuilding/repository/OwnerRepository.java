package com.dhanubuilding.repository;

import com.dhanubuilding.dto.OwnerDTO;

import java.util.List;

public interface OwnerRepository {
	List<OwnerDTO> findOwners(String petType);

	List<OwnerDTO> updatePetDetailsWithoutCallable(String petType);
	
	List<OwnerDTO> updatePetDetailsWithCallable(String petType);
}
