package com.shubhlabh.erp.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="app_state")
public class AppState {
 @Id private Long id=1L;
 @Lob @Column(name="state_json", nullable=false, columnDefinition="LONGTEXT")
 private String stateJson;
 private LocalDateTime updatedAt=LocalDateTime.now();
 public Long getId(){return id;}
 public String getStateJson(){return stateJson;}
 public void setStateJson(String value){this.stateJson=value;this.updatedAt=LocalDateTime.now();}
 public LocalDateTime getUpdatedAt(){return updatedAt;}
}
