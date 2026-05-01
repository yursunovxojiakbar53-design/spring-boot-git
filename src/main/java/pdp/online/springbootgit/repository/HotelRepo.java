package pdp.online.springbootgit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pdp.online.springbootgit.entity.Hotel;

public interface HotelRepo extends JpaRepository<Hotel,Integer> {
}
