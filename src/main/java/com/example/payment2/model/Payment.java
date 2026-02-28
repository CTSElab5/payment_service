package com.example.payment2.model;

public class Payment {
  private Integer id;
  private Integer orderId;
  private Double amount;
  private String method;
  private String status;

  public Payment() {}

  public Payment(Integer id, Integer orderId, Double amount, String method, String status) {
    this.id = id;
    this.orderId = orderId;
    this.amount = amount;
    this.method = method;
    this.status = status;
  }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }

  public Integer getOrderId() { return orderId; }
  public void setOrderId(Integer orderId) { this.orderId = orderId; }

  public Double getAmount() { return amount; }
  public void setAmount(Double amount) { this.amount = amount; }

  public String getMethod() { return method; }
  public void setMethod(String method) { this.method = method; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
}