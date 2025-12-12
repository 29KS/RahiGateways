package com.rahigatewaysapi.controller;

import com.rahigatewaysapi.dto.CallbackRequestDto;
import com.rahigatewaysapi.entity.RequestCallback;
import com.rahigatewaysapi.service.RequestCallbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/callback")
@CrossOrigin
public class RequestCallbackController {

    @Autowired
    private RequestCallbackService callbackService;

    @PostMapping("/submit")
    public String submitCallback(@RequestBody CallbackRequestDto dto) {

        callbackService.submitCallback(
                dto.getFullName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getMessage(),
                dto.getPackageId()
        );

        return "Callback request submitted successfully!";
    }
}
