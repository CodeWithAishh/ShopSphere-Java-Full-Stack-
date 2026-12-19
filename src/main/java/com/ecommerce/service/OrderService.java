package com.ecommerce.service;
import com.ecommerce.dto.PlaceOrderRequest; import com.ecommerce.entity.*; import com.ecommerce.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.ArrayList; import java.util.List;
@Service public class OrderService {
 private final CustomerOrderRepository orders; private final UserRepository users; private final ProductRepository products;
 public OrderService(CustomerOrderRepository orders,UserRepository users,ProductRepository products){this.orders=orders;this.users=users;this.products=products;}
 @Transactional public CustomerOrder placeOrder(PlaceOrderRequest request){
  User user=users.findById(request.getUserId()).orElseThrow(()->new IllegalArgumentException("User not found")); CustomerOrder order=new CustomerOrder();order.setUser(user);List<OrderItem> items=new ArrayList<>();double total=0;
  for(PlaceOrderRequest.Item r:request.getItems()){if(r.getQuantity()<1)throw new IllegalArgumentException("Quantity must be at least 1");Product p=products.findById(r.getProductId()).orElseThrow(()->new IllegalArgumentException("Product not found: "+r.getProductId()));if(p.getQuantity()<r.getQuantity())throw new IllegalArgumentException("Not enough stock for "+p.getName());p.setQuantity(p.getQuantity()-r.getQuantity());products.save(p);OrderItem i=new OrderItem();i.setOrder(order);i.setProduct(p);i.setQuantity(r.getQuantity());i.setUnitPrice(p.getPrice());items.add(i);total+=p.getPrice()*r.getQuantity();}
  order.setItems(items);order.setTotal(Math.round(total*100.0)/100.0);return orders.save(order);
 }
 @Transactional(readOnly=true) public List<CustomerOrder> getOrdersForUser(Long id){if(!users.existsById(id))throw new IllegalArgumentException("User not found");return orders.findByUserIdOrderByCreatedAtDesc(id);}
}
