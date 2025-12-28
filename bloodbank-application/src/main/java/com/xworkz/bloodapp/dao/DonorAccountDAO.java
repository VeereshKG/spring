package com.xworkz.bloodapp.dao;

import com.xworkz.bloodapp.dto.DonorAccountDTO;

public interface DonorAccountDAO {


    boolean save(DonorAccountDTO dto);

    DonorAccountDTO findByUserName(String userName);

    boolean updateDonorDetails(DonorAccountDTO dto);

    boolean deleteByUserName(String userName);

}
