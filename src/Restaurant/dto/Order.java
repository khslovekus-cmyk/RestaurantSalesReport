package Restaurant.dto;

import java.io.Serializable;
import java.util.Map;

//abstract 클래스
public abstract class Order implements Serializable {
    private static final long serialVersionUID = 1L;


    //기본 생성자 추가
    public Order() {}

    public Order(OrderType type, Map<Food, Integer> orderedFoods) {
        this.type = type;
        this.orderedFoods = orderedFoods;
    }

    private int orderNo;
    private OrderType type;
    private Map<Food, Integer> orderedFoods;



    public int getTotalPrice() {
        int totalprice = 0;
        for ( Food food : orderedFoods.keySet()) {
            totalprice += food.getPrice() * orderedFoods.get(food);
        }
        return totalprice;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderNo=" + orderNo +
                ", type=" + type +
                ", orderedFoods=" + orderedFoods +
                '}';
    }

    public int getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(int orderNo) {
        this.orderNo = orderNo;
    }

    public OrderType getType() {
        return type;
    }

    public void setType(OrderType type) {
        this.type = type;
    }

    public Map<Food, Integer> getOrderedFoods() {
        return orderedFoods;
    }

    public void setOrderedFoods(Map<Food, Integer> orderedFoods) {
        this.orderedFoods = orderedFoods;
    }
}
