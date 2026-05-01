package pdp.online.springbootgit.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pdp.online.springbootgit.entity.Rooms;

public interface RoomRepo extends JpaRepository<Rooms,Integer> {
    Page<Rooms> findByHotelId(Integer hotelId, Pageable pageable);
}
