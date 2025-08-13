package com.pragma.notification.infrastructure.input.rest;

import com.pragma.notification.application.dto.request.OrderReadyRequestDto;
import com.pragma.notification.application.dto.response.ObjectResponseDto;
import com.pragma.notification.application.handler.INotificationHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationRestController {

    private final INotificationHandler notificationHandler;

    @Operation(summary = "go notification")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All objects returned",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = ObjectResponseDto.class)))),
            @ApiResponse(responseCode = "404", description = "No data found", content = @Content)
    })
    @PreAuthorize("hasRole('EMPLEADO')")
    @PostMapping("/order-ready")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void orderReady(@Valid @RequestBody OrderReadyRequestDto dto) {
        notificationHandler.notifyOrderReady(dto);
    }
}