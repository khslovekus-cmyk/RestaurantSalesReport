package Restaurant.dto;

import java.io.Serializable;

public class Food implements Serializable {
    private static final long serialVersionUID = 1L;

    private int foodNo;
    private String foodName;
    private int price;

    //기본 생성자 추가
    public Food() {}

    public Food(String foodName, int price) {
        this.foodName = foodName;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Food{" +
                "foodNo=" + foodNo +
                ", foodName='" + foodName + '\'' +
                ", price=" + price +
                '}';
    }

    public int getFoodNo() {
        return foodNo;
    }

    public void setFoodNo(int foodNo) {
        this.foodNo = foodNo;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
