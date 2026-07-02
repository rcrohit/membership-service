package com.firstclub.membership.repository;

import com.firstclub.membership.entity.UserProfile;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository
        extends AbstractInMemoryRepository<UserProfile> {

}
