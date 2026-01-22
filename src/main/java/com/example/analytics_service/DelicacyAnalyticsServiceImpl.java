package com.example.analytics_service;

import com.example.grpc.analytics.DelicacyAnalyticsServiceGrpc;
import com.example.grpc.analytics.DelicacyAnalyticsRequest;
import com.example.grpc.analytics.DelicacyAnalyticsResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class DelicacyAnalyticsServiceImpl
        extends DelicacyAnalyticsServiceGrpc.DelicacyAnalyticsServiceImplBase {

    @Override
    public void analyzeDelicacy(
            DelicacyAnalyticsRequest request,
            StreamObserver<DelicacyAnalyticsResponse> responseObserver
    ) {
        int score = (int) (Math.random() * 100);
        String verdict = score > 60 ? "RECOMMENDED" : "NOT_RECOMMENDED";

        DelicacyAnalyticsResponse response =
                DelicacyAnalyticsResponse.newBuilder()
                        .setDelicacyId(request.getDelicacyId())
                        .setScore(score)
                        .setVerdict(verdict)
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
