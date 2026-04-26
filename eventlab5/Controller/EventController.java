package com.example.eventlab5.Controller;

import com.example.eventlab5.ApiRespond.ApiRespond;
import com.example.eventlab5.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();
    @GetMapping("/get")
    public ArrayList<Event> getEvents(){
        return events;
    }
    @PostMapping("/add")
    public ApiRespond addEvent(@RequestBody Event event){
        events.add(event);
        return  new ApiRespond("Added successfully");

    }
    @PutMapping("/update/{id}")
    public ApiRespond updateEvent(@PathVariable String id ,@RequestBody Event event ){
        for (int i = 0; i <events.size() ; i++) {
            if(events.get(i).getID().equals(id)){
                events.set(i,event);
                return new ApiRespond("Updated successfully");
            }
        }return new ApiRespond("Did not Update successfully");
    }
    @DeleteMapping("/delete/{id}")
    public ApiRespond deleteEvent(@PathVariable String id){
        for (Event e : events){
            if(e.getID().equals(id)){
                events.remove(e);
                return new ApiRespond("Deleted successfully");
            }
        }return new ApiRespond("Did not Delete successfully");
    }
    @GetMapping("/change-capacity/{id}/{capacity}")
    public ApiRespond changeCapacity(@PathVariable String id ,@PathVariable int capacity){
        for (Event e : events){
            if(e.getID().equals(id)){
                 e.setCapacity(capacity);
                return new ApiRespond("Capacity changed successfully to "+e.getCapacity());
            }
        }return new ApiRespond("Capacity  did not change successfully");
    }
    @GetMapping("/search-ID/{id}")
    public Event searchByID (@PathVariable String id ){
        for (Event e : events){
            if(e.getID().equals(id)){
                return e;
            }
        }return null;
    }

}
