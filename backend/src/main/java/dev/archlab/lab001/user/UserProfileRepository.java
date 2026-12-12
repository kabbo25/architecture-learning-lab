package dev.archlab.lab001.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    List<UserProfile> findAllByOrderByUserIdAsc();

    Optional<UserProfile> findTopByOrderByUserIdDesc();
}
