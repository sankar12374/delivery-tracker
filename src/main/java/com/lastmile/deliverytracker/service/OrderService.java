package com.lastmile.deliverytracker.service;

import com.lastmile.deliverytracker.dto.CreateOrderRequest;
import com.lastmile.deliverytracker.dto.OrderResponse;
import com.lastmile.deliverytracker.entity.Order;
import com.lastmile.deliverytracker.entity.User;
import com.lastmile.deliverytracker.entity.Zone;
import com.lastmile.deliverytracker.enums.OrderStatus;
import com.lastmile.deliverytracker.enums.PaymentType;
import com.lastmile.deliverytracker.repository.CodRateRepository;
import com.lastmile.deliverytracker.repository.OrderRepository;
import com.lastmile.deliverytracker.repository.RateCardRepository;
import com.lastmile.deliverytracker.repository.UserRepository;
import com.lastmile.deliverytracker.repository.ZoneRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ZoneRepository zoneRepository;
    private final RateCardRepository rateCardRepository;
    private final CodRateRepository codRateRepository;

    public OrderService(
            OrderRepository orderRepository,
            UserRepository userRepository,
            ZoneRepository zoneRepository,
            RateCardRepository rateCardRepository,
            CodRateRepository codRateRepository
    ) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
        this.rateCardRepository = rateCardRepository;
        this.codRateRepository = codRateRepository;
    }

    public OrderResponse createOrder(
            CreateOrderRequest request,
            String customerEmail
    ) {

        User customer = userRepository
                .findByEmail(customerEmail)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Zone pickupZone = zoneRepository
                .findById(request.getPickupZoneId())
                .orElseThrow(() ->
                        new RuntimeException("Pickup zone not found"));

        Zone dropZone = zoneRepository
                .findById(request.getDropZoneId())
                .orElseThrow(() ->
                        new RuntimeException("Drop zone not found"));

        double volumetricWeight =
                (request.getLength()
                        * request.getBreadth()
                        * request.getHeight()) / 5000.0;

        double billableWeight =
                Math.max(
                        request.getActualWeight(),
                        volumetricWeight
                );

        var rateCard = rateCardRepository
                .findByPickupZoneIdAndDropZoneIdAndOrderType(
                        pickupZone.getId(),
                        dropZone.getId(),
                        request.getOrderType()
                )
                .orElseThrow(() ->
                        new RuntimeException("Rate card not configured"));

        double deliveryCharge =
                billableWeight * rateCard.getRatePerKg();

        double codSurcharge = 0.0;

        if (request.getPaymentType() == PaymentType.COD) {

            var codRate = codRateRepository
                    .findByOrderType(request.getOrderType())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "COD rate not configured"
                            ));

            codSurcharge = codRate.getSurcharge();
        }

        double totalCharge =
                deliveryCharge + codSurcharge;

        Order order = new Order();

        order.setCustomer(customer);
        order.setPickupAddress(request.getPickupAddress());
        order.setPickupZone(pickupZone);
        order.setDropAddress(request.getDropAddress());
        order.setDropZone(dropZone);

        order.setLength(request.getLength());
        order.setBreadth(request.getBreadth());
        order.setHeight(request.getHeight());

        order.setActualWeight(request.getActualWeight());
        order.setVolumetricWeight(volumetricWeight);
        order.setBillableWeight(billableWeight);

        order.setOrderType(request.getOrderType());
        order.setPaymentType(request.getPaymentType());

        order.setDeliveryCharge(deliveryCharge);
        order.setCodSurcharge(codSurcharge);
        order.setTotalCharge(totalCharge);

        order.setStatus(OrderStatus.CREATED);

        Order savedOrder = orderRepository.save(order);

        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getPickupAddress(),
                savedOrder.getDropAddress(),
                savedOrder.getActualWeight(),
                savedOrder.getVolumetricWeight(),
                savedOrder.getBillableWeight(),
                savedOrder.getOrderType(),
                savedOrder.getPaymentType(),
                savedOrder.getDeliveryCharge(),
                savedOrder.getCodSurcharge(),
                savedOrder.getTotalCharge(),
                savedOrder.getStatus()
        );
    }
}