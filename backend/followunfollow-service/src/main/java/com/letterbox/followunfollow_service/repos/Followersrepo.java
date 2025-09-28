package com.letterbox.followunfollow_service.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.letterbox.followunfollow_service.models.Followers;

public interface Followersrepo  extends JpaRepository<Followers, Integer>{

}
