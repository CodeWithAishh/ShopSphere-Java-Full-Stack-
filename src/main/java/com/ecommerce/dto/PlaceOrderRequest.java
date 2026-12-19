package com.ecommerce.dto;
import jakarta.validation.Valid; import jakarta.validation.constraints.Min; import jakarta.validation.constraints.NotEmpty; import jakarta.validation.constraints.NotNull; import java.util.List;
public class PlaceOrderRequest {
 @NotNull(message="User ID is required") private Long userId; @NotEmpty(message="Cart cannot be empty") @Valid private List<Item> items;
 public Long getUserId(){return userId;} public void setUserId(Long id){userId=id;} public List<Item> getItems(){return items;} public void setItems(List<Item> items){this.items=items;}
 public static class Item { @NotNull(message="Product ID is required") private Long productId; @Min(value=1,message="Quantity must be at least 1") private int quantity; public Long getProductId(){return productId;} public void setProductId(Long id){productId=id;} public int getQuantity(){return quantity;} public void setQuantity(int q){quantity=q;} }
}
