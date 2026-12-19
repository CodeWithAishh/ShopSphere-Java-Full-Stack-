package com.ecommerce.entity;
import com.fasterxml.jackson.annotation.JsonBackReference; import jakarta.persistence.*;
@Entity @Table(name="order_items") public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="order_id") @JsonBackReference private CustomerOrder order;
 @ManyToOne(optional=false) @JoinColumn(name="product_id") private Product product;
 @Column(nullable=false) private int quantity; @Column(nullable=false) private double unitPrice;
 public Long getId(){return id;} public void setId(Long id){this.id=id;} public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder order){this.order=order;} public Product getProduct(){return product;} public void setProduct(Product product){this.product=product;} public int getQuantity(){return quantity;} public void setQuantity(int quantity){this.quantity=quantity;} public double getUnitPrice(){return unitPrice;} public void setUnitPrice(double unitPrice){this.unitPrice=unitPrice;}
}
