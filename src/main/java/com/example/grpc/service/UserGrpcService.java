
package com.example.grpc.service;


import com.example.grpc.model.User;
import com.example.grpc.proto.Empty;
import com.example.grpc.proto.UserListResponse;
import com.example.grpc.proto.UserRequest;
import com.example.grpc.proto.UserResponse;
import com.example.grpc.proto.UserServiceGrpc;
import com.example.grpc.repository.UserRepository;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
public class UserGrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final UserRepository userRepository;

    public UserGrpcService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void getUserById(UserRequest request, StreamObserver<UserResponse> responseObserver) {
        Long userId = request.getId();
        User user = userRepository.findById(userId);

        if (user == null) {
            responseObserver.onError(
                Status.NOT_FOUND
                    .withDescription("User not found for id: " + userId)
                    .asRuntimeException()
            );
            return;
        }

        UserResponse response = UserResponse.newBuilder()
                .setId(user.getId())
                .setName(user.getName())
                .setEmail(user.getEmail())
                .setPhone(user.getPhone())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getAllUsers(Empty request, StreamObserver<UserListResponse> responseObserver) {
        List<User> users = userRepository.findAll();

        UserListResponse.Builder responseBuilder = UserListResponse.newBuilder();

        for (User user : users) {
            responseBuilder.addUsers(
                    UserResponse.newBuilder()
                            .setId(user.getId())
                            .setName(user.getName())
                            .setEmail(user.getEmail())
                            .setPhone(user.getPhone())
                            .build()
            );
        }

        responseObserver.onNext(responseBuilder.build());
        responseObserver.onCompleted();
    }
}