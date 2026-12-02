package com.shubhlabh.erp.controller;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shubhlabh.erp.model.AppState;
import com.shubhlabh.erp.repository.AppStateRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/state")
public class StateController {
 private final AppStateRepository repository;
 private final ObjectMapper mapper;
 public StateController(AppStateRepository repository,ObjectMapper mapper){this.repository=repository;this.mapper=mapper;}
 @GetMapping
 public ResponseEntity<?> read(){
   AppState state=repository.findById(1L).orElse(null);
   if(state==null) return ResponseEntity.ok(Map.of("state", Map.of()));
   try { return ResponseEntity.ok(Map.of("state",mapper.readTree(state.getStateJson()),"updatedAt",state.getUpdatedAt())); }
   catch(Exception ex){return ResponseEntity.internalServerError().body(Map.of("error","Stored state is invalid JSON"));}
 }
 @PutMapping
 public ResponseEntity<?> write(@RequestBody JsonNode body){
   if(body==null || !body.isObject()) return ResponseEntity.badRequest().body(Map.of("error","Expected a JSON object"));
   try {
     String json=mapper.writeValueAsString(body);
     AppState state=repository.findById(1L).orElseGet(AppState::new);
     state.setStateJson(json);
     repository.save(state);
     return ResponseEntity.ok(Map.of("saved",true,"updatedAt",state.getUpdatedAt()));
   } catch(Exception ex){return ResponseEntity.internalServerError().body(Map.of("error","Could not save state"));}
 }
}
