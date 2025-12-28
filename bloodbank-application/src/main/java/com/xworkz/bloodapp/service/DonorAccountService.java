package com.xworkz.bloodapp.service;

import com.xworkz.bloodapp.dto.DonorAccountDTO;

public interface DonorAccountService {


    boolean validateAndSave(DonorAccountDTO dto);

    DonorAccountDTO findByUserName(String userName);

    boolean updateDonor(DonorAccountDTO dto);

    boolean deleteByUserName(String userName);
}
