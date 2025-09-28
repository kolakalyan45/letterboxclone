package com.letterbox.followunfollow_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterbox.followunfollow_service.models.Following;

public interface FollowingRepo extends JpaRepository<Following, Integer> {

}
