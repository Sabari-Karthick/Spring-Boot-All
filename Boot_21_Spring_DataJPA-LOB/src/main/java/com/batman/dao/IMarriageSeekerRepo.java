package com.batman.dao;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.batman.bo.MarriageSeeker;

public interface IMarriageSeekerRepo extends PagingAndSortingRepository<MarriageSeeker, Long> {

}
