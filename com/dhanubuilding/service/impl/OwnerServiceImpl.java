package com.dhanubuilding.service.impl;

import com.dhanubuilding.dto.OwnerDTO;
import com.dhanubuilding.enums.PetType;
import com.dhanubuilding.repository.OwnerRepository;
import com.dhanubuilding.repository.impl.OwnerRepositoryImpl;
import com.dhanubuilding.service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements OwnerService {
	private OwnerRepository ownerRepository;

	public OwnerServiceImpl() {
		this.ownerRepository = new OwnerRepositoryImpl();
	}

	@Override
	public List<OwnerDTO> findOwners(PetType petType) {
		return ownerRepository.findOwners(petType.toString());
	}

	@Override
	public List<OwnerDTO> updatePetDetails(PetType petType, boolean useCallable) {
		if (useCallable) {
			return ownerRepository.updatePetDetailsWithCallable(petType.toString());
		} else {
			return ownerRepository.updatePetDetailsWithoutCallable(petType.toString());
		}
	}
}
