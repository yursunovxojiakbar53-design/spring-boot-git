package pdp.online.springbootgit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import pdp.online.springbootgit.dto.RoomDto;
import pdp.online.springbootgit.entity.Hotel;
import pdp.online.springbootgit.entity.Rooms;
import pdp.online.springbootgit.repository.HotelRepo;
import pdp.online.springbootgit.repository.RoomRepo;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {
    @Autowired
    private RoomRepo roomRepo;
    @Autowired
    private HotelRepo hotelRepo;

    @GetMapping
    public List<Hotel> findAll() {
        return hotelRepo.findAll();
    }
    @PostMapping
    public Hotel save(@RequestBody Hotel hotel) {
        return hotelRepo.save(hotel);
    }

    @GetMapping("/room")
    public Page<Rooms> findByHotel(@RequestParam Integer hotelId, Pageable pageable) {
          return roomRepo.findByHotelId(hotelId, pageable);
    }
    @PostMapping("/room")
    public Rooms save(@RequestBody Rooms rooms) {
        return roomRepo.save(rooms);
    }
    @PostMapping("/room")
    public Rooms update(@RequestBody RoomDto dto) {
        Hotel hotel = hotelRepo.findById(dto.getHotelId()).orElseThrow(() -> new RuntimeException("Not found hotel"));
        Rooms rooms=new Rooms();
        rooms.setHotel(hotel);
        rooms.setFloor(dto.getFloor());
        rooms.setSize(dto.getSize());
        rooms.setNumber(dto.getNumber());
        return roomRepo.save(rooms);
    }


}
