package com.sobow.jpa.models.embedded;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable // this annotation will tell hibernate this is embedded entity
public class OrderId implements Serializable {
    
    private String username;
    
    private LocalDateTime orderDate;
}
