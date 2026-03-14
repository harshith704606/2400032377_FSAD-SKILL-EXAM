package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.service.HotelService;

@RestController
public class HotelController {

    @Autowired
    HotelService service;

    @PostMapping("/addhotel")
    public Hotel addHotel(@RequestBody Hotel h)
    {
        return service.addHotel(h);
    }

    @PutMapping("/updatehotel")
    public Hotel updateHotel(@RequestBody Hotel h)
    {
        return service.updateHotel(h);
    }
}