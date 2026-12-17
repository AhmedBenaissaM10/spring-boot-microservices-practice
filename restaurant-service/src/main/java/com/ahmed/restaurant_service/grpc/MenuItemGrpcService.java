package com.ahmed.restaurant_service.grpc;

import com.ahmed.restaurant_service.MenuItemNotFoundException;
import com.ahmed.restaurant_service.MenuItemService;
import com.ahmed.restaurant_service.dto.MenuItemResponse;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;
import com.ahmed.grpc.menu.*;
@GrpcService
@RequiredArgsConstructor
public class MenuItemGrpcService extends MenuItemServiceGrpc.MenuItemServiceImplBase {
    private final MenuItemService menuItemService;

    @Override
    public void getMenuItem(GetMenuItemRequest request, StreamObserver<GetMenuItemReply> responseObserver) {
        try{
            MenuItemResponse item = menuItemService.getMenuItemById(request.getId());
            GetMenuItemReply reply = GetMenuItemReply.newBuilder()
                    .setId(item.id())
                    .setPrice(item.price().toPlainString())
                    .setAvailable(item.available())
                    .build();
            responseObserver.onNext(reply);
            responseObserver.onCompleted();
        } catch (MenuItemNotFoundException e){
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }
}
