package com.nt.beans;

import java.time.LocalDateTime;
import org.springframework.stereotype.Component;  // ✅ Required import

@Component("wmg")  // ✅ Correct annotation
public class WishMessageGenerator {
    // HAS-A Property
	@AutoWired //Annotation marking the HAS-A Property for dependency injection/management
    private LocalDateTime ldt;

    // Optionally: setters/getters or constructor for DI
}
              