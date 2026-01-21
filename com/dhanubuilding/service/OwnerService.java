package com.dhanubuilding.service;

import com.dhanubuilding.dto.OwnerDTO;
import com.dhanubuilding.enums.PetType;

import java.util.List;

public interface OwnerService {
	List<OwnerDTO> findOwners(PetType petType);

	List<OwnerDTO> updatePetDetails(PetType petType, boolean useCallable);
}