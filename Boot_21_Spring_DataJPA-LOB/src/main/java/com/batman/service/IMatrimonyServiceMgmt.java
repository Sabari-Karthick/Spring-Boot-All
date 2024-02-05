package com.batman.service;

import java.util.Optional;

import com.batman.bo.MarriageSeeker;

public interface IMatrimonyServiceMgmt {
    String registerUser(MarriageSeeker  seeker);
    Optional<MarriageSeeker> searchSeekerById(Long id);
}
