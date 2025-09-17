package com.ecommerce.interfaces.rest;

import com.ecommerce.application.command.CreateOrderCommand;
import com.ecommerce.application.command.PayOrderCommand;
import com.ecommerce.application.query.*;
import com.ecommerce.application.service.OrderApplicationService;
import com.ecommerce.interfaces.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 订单REST控制器
 */
@RestController
@RequestMapping("/api/orders")
@Tag(name = "订单管理", description = "订单相关API")
public class OrderController {
    
    private final OrderApplicationService orderApplicationService;
    private final OrderQueryService orderQueryService;
    
    public OrderController(OrderApplicationService orderApplicationService, 
                          OrderQueryService orderQueryService) {
        this.orderApplicationService = orderApplicationService;
        this.orderQueryService = orderQueryService;
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "创建订单", description = "创建新的订单")
    public ApiResponse<String> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        CreateOrderCommand command = mapToCommand(request);
        String orderId = orderApplicationService.createOrder(command);
        return ApiResponse.success("订单创建成功", orderId);
    }
    
    @PostMapping("/{orderId}/pay")
    @Operation(summary = "支付订单", description = "支付指定订单")
    public ApiResponse<Void> payOrder(
            @Parameter(description = "订单ID") @PathVariable String orderId,
            @Parameter(description = "用户ID") @RequestParam String userId) {
        
        PayOrderCommand command = new PayOrderCommand(orderId, userId);
        orderApplicationService.payOrder(command);
        return ApiResponse.success("订单支付成功", null);
    }
    
    @PostMapping("/{orderId}/ship")
    @Operation(summary = "发货", description = "订单发货")
    public ApiResponse<Void> shipOrder(
            @Parameter(description = "订单ID") @PathVariable String orderId) {
        
        orderApplicationService.shipOrder(orderId);
        return ApiResponse.success("订单发货成功", null);
    }
    
    @PostMapping("/{orderId}/complete")
    @Operation(summary = "完成订单", description = "完成指定订单")
    public ApiResponse<Void> completeOrder(
            @Parameter(description = "订单ID") @PathVariable String orderId) {
        
        orderApplicationService.completeOrder(orderId);
        return ApiResponse.success("订单完成", null);
    }
    
    @PostMapping("/{orderId}/cancel")
    @Operation(summary = "取消订单", description = "取消指定订单")
    public ApiResponse<Void> cancelOrder(
            @Parameter(description = "订单ID") @PathVariable String orderId,
            @Parameter(description = "用户ID") @RequestParam String userId) {
        
        orderApplicationService.cancelOrder(orderId, userId);
        return ApiResponse.success("订单取消成功", null);
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "查询用户订单", description = "分页查询用户的订单列表")
    public ApiResponse<OrderPageResult> getUserOrders(
            @Parameter(description = "用户ID") @PathVariable String userId,
            @Parameter(description = "页码") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "20") int size) {
        
        OrderPageResult result = orderQueryService.findOrdersByUserId(userId, page, size);
        return ApiResponse.success(result);
    }
    
    @GetMapping("/search")
    @Operation(summary = "搜索订单", description = "根据条件搜索订单")
    public ApiResponse<OrderPageResult> searchOrders(@Valid OrderSearchRequest request) {
        OrderSearchCriteria criteria = OrderSearchCriteria.builder()
            .userId(request.userId())
            .status(request.status())
            .startDate(request.startDate())
            .endDate(request.endDate())
            .keyword(request.keyword())
            .page(request.page())
            .size(request.size())
            .build();
        
        OrderPageResult result = orderQueryService.searchOrders(criteria);
        return ApiResponse.success(result);
    }
    
    @GetMapping("/statistics")
    @Operation(summary = "订单统计", description = "获取订单统计信息")
    public ApiResponse<OrderStatistics> getOrderStatistics(
            @Parameter(description = "开始日期") @RequestParam(required = false) String startDate,
            @Parameter(description = "结束日期") @RequestParam(required = false) String endDate) {
        
        OrderStatistics statistics = orderQueryService.getOrderStatistics(startDate, endDate);
        return ApiResponse.success(statistics);
    }
    
    @GetMapping("/user/{userId}/statistics")
    @Operation(summary = "用户订单统计", description = "获取用户订单统计信息")
    public ApiResponse<UserOrderStatistics> getUserOrderStatistics(
            @Parameter(description = "用户ID") @PathVariable String userId) {
        
        UserOrderStatistics statistics = orderQueryService.getUserOrderStatistics(userId);
        return ApiResponse.success(statistics);
    }
    
    /**
     * 请求DTO转换为命令对象
     */
    private CreateOrderCommand mapToCommand(CreateOrderRequest request) {
        List<CreateOrderCommand.OrderItemCommand> items = request.items().stream()
            .map(item -> new CreateOrderCommand.OrderItemCommand(
                item.productId(),
                item.productName(),
                item.quantity(),
                item.unitPrice()
            ))
            .collect(Collectors.toList());
        
        CreateOrderCommand.ShippingAddressCommand shippingAddress = new CreateOrderCommand.ShippingAddressCommand(
            request.shippingAddress().receiverName(),
            request.shippingAddress().receiverPhone(),
            request.shippingAddress().province(),
            request.shippingAddress().city(),
            request.shippingAddress().district(),
            request.shippingAddress().detailAddress(),
            request.shippingAddress().postalCode()
        );
        
        return new CreateOrderCommand(request.userId(), items, shippingAddress);
    }
}