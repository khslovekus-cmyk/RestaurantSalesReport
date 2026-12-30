package Restaurant.dto;

import java.util.Map;

public class DeliveryOrder extends Order {
    private String buyerPhone;
    private String buyerAddress;

    //기본 생성자 추가
    public DeliveryOrder() {}

    public DeliveryOrder(String buyerPhone, String buyerAddress, Map<Food,Integer> orderedFoods) {
        super(OrderType.DELIVERY, orderedFoods);
        this.buyerPhone = buyerPhone;
        this.buyerAddress = buyerAddress;
    }

    @Override
    public String toString() {
        String result = "주문번호(" + getOrderNo() + "번) [배달] ";
        int sum = 0;
        int count = 0;

        for (Food f : getOrderedFoods().keySet()) {
            if (count > 0) {
                result = result + " / ";
            }
            int qty = getOrderedFoods().get(f);
            result = result + f.getFoodName() + " " + f.getPrice() + "원 " + qty + "개";
            sum = sum + (f.getPrice() * qty);
            count++;
        }

        result = result + " (합계 " + sum + "원), 전화번호: " + buyerPhone + ", 주소: " + buyerAddress;
        return result;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }

    public String getBuyerAddress() {
        return buyerAddress;
    }

    public void setBuyerAddress(String buyerAddress) {
        this.buyerAddress = buyerAddress;
    }
}
