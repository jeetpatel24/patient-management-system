package com.pm.billingservice.grpc;

// We need to tell Spring boot that this is a grc service

import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class);

    // we are overriding the method createBillingAccount as it is generated in BillingServiceImplBase class
    // because we have specified that method in proto file
    @Override
    public void createBillingAccount(billing.BillingRequest billingRequest,
                                     StreamObserver<billing.BillingResponse> responseObserver) {

        log.info("createBillingAccount request received {}",  billingRequest.toString());

        // Business logic - e.g. save to DB, perform calculations, etc.

        BillingResponse response = BillingResponse.newBuilder()
                .setAccountId("12345")
                .setStatus("ACTIVE")
                .build();

        responseObserver.onNext(response); // return the response back to client
        responseObserver.onCompleted();    // response is completed, and we are ready to end the cycle
    }
}
