package com.batman.service;

import com.batman.bo.CoronnaVaccine;

public interface ICoronaVaccineMgmtService {
     Iterable<CoronnaVaccine> fetchDetails(boolean asc,String ...properties);
     Iterable<CoronnaVaccine> fetchByPageNumber(int pageNumber,int pageSize,boolean asc,String property);
     void fetchByPageSize ( int pageSize);
}
