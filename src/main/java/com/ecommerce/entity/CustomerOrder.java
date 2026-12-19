package com.ecommerce.entity;
import com.fasterxml.jackson.annotation.JsonManagedReference; import jakarta.persistence.*; import java.time.LocalDateTime; import java.util.ArrayList; import java.util.List;
@Entity @Table(name="customer_orders") public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @Column(nullable=false) private double total;
 @Column(nullable=false) private String status="PLACED";
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) @JsonManagedReference private List<OrderItem> items=new ArrayList<>();
 public Long getId(){return id;} public void setId(Long id){this.id=id;} public User getUser(){return user;} public void setUser(User user){this.user=user;} public double getTotal(){return total;} public void setTotal(double total){this.total=total;} public String getStatus(){return status;} public void setStatus(String status){this.status=status;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime t){createdAt=t;} public List<OrderItem> getItems(){return items;} public void setItems(List<OrderItem> items){this.items=items;}
}
