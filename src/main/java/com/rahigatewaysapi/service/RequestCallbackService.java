package com.rahigatewaysapi.service;

import com.rahigatewaysapi.entity.PackageEntity;
import com.rahigatewaysapi.entity.RequestCallback;
import com.rahigatewaysapi.repository.PackageRepository;
import com.rahigatewaysapi.repository.RequestCallbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RequestCallbackService {

    @Autowired
    private RequestCallbackRepository requestCallbackRepo;

    @Autowired
    private PackageRepository packageRepo;

    public RequestCallback submitCallback(
            String firstName,
            String lastName,
            String email,
            String phone,
            Integer noOfPassengers,
            java.time.LocalDate travelDate,
            String message,
            String packageId
    ) {
        PackageEntity pkg = packageRepo.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        RequestCallback rc = new RequestCallback();
        rc.setFirstName(firstName);
        rc.setLastName(lastName);
        rc.setEmail(email);
        rc.setPhone(phone);
        rc.setNoOfPassengers(noOfPassengers);
        rc.setTravelDate(travelDate);
        rc.setMessage(message);
        rc.setPkg(pkg);

        return requestCallbackRepo.save(rc);
    }
}
