package Restaurant.dto;

import java.util.Map;

public class StoreOrder extends Order {

    private int tableNo;

    //기본 생성자 추가
    public StoreOrder() {}

    public StoreOrder(int tableNo, Map<Food,Integer> orderedFoods) {
        super (OrderType.STORE, orderedFoods);
        this.tableNo = tableNo;
    }

    @Override
    public String toString() {
        String result = "주문번호(" + getOrderNo() + "번) [매장] ";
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

        result = result + " (합계 " + sum + "원), 테이블 번호: " + tableNo;
        return result;
    }

    public int getTableNo() {
        return tableNo;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = tableNo;
    }
}
