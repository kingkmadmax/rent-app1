package com.kirubel.rental.rental_system.controller.renter;
// package com.kirubel.rental.rental_system.controller;

// import com.kirubel.rental.rental_system.dto.BookingDto;
// import com.kirubel.rental.rental_system.model.Booking;
// import com.kirubel.rental.rental_system.service.BookingService;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.core.annotation.AuthenticationPrincipal;
// import org.springframework.security.oauth2.jwt.Jwt;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/bookings")
// public class BookingController {

//     @Autowired
//     private BookingService bookingService;

//     @PostMapping
//     public ResponseEntity<Booking> createBooking(
//             @RequestBody BookingDto request,
//             @AuthenticationPrincipal Jwt jwt
//     ) {

//         String userId = jwt.getSubject();

//         Booking booking = bookingService.createBooking(request, userId);

//         return ResponseEntity.ok(booking);
//     }
// }