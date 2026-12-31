package Restaurant.service;

import Restaurant.dto.Food;
import Restaurant.dto.Order;
import Restaurant.dto.OrderType;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RestaurantService {

    private static final String FILE_NAME = "food.dat";

    //메뉴 목록과 주문 목록을 각각 분리
    private ArrayList<Food> foodlist = new ArrayList<>();
    private ArrayList<Order> orderlist = new ArrayList<>();
    private int nextOrderNo = 0;

    //food.dat 파일에서 메뉴 목록 읽기
    public String loadFoods() {
        File file = new File(FILE_NAME);
        if(!file.exists()) {
            return FILE_NAME + "파일이 없어 빈 목록으로 시작합니다.";
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            foodlist = (ArrayList<Food>) ois.readObject();

            return FILE_NAME + "에서 메뉴" + foodlist.size() + "을 불러왔습니다.";
        } catch (FileNotFoundException e) {
            foodlist = new ArrayList<>();
            return FILE_NAME + "파일이 없어 빈 목록으로 시작합니다.";
        } catch (IOException | ClassNotFoundException e) {
            foodlist = new ArrayList<>();
            return FILE_NAME + "파일을 읽지 못해 빈 목록으로 시작합니다. (" + e.getMessage() + ")";
        }
    }
        //메뉴 목록(ArrayList) 전체를 food.dat에 객체로 저장.
        public boolean saveFoods() {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                oos.writeObject(foodlist);
                return true;
            } catch (IOException e) {
                return false;
            }
        }

        //마지막 메뉴의 번호 +1르 메뉴번호로 부여 등록. 부여번호 반환. 메뉴가 없으면 1부터 시작.
        public int addFood(Food food) {
           int newFoodNo = foodlist.size() + 1;
           food.setFoodNo(newFoodNo);
           foodlist.add(food);
            return newFoodNo;
        }

        //전체 메뉴 목록을 반환한다.
        public ArrayList<Food> getAllFoods() { return foodlist;}

        //메뉴번호로 메뉴를 찾는다. 없으면 null을 반환한다.
        public Food findFood(int foodNo) {
            for (Food f : foodlist) {
                //가져온 메뉴 번호와 찾으려는 번호가 같은지 비교 (==사용)
                if(f.getFoodNo() == foodNo) {
                    return f; //찾으면 바로 그 메뉴 객체를 반환하고 끝낸다.
                }
            }
            return null; //찾아봤는데 없으면 null 반환
        }

        //주문번호(nextOrderNo +1 )를 부여해 등록. 부여 번호 반환
        public int addOrder(Order order) {
         nextOrderNo++;
         order.setOrderNo(nextOrderNo);
         orderlist.add(order);
            return nextOrderNo;
        }

        //전체 주문 목록을 반환
        public ArrayList<Order> getAllOrders() {return orderlist;}

        //해당 구분 주문의 합계 금액 반환
        public int getSalesTotal(OrderType type) {
        int total = 0; // 1. 합계를 담을 곳(0원부터 시작)
            //2.전체 주문 목록을 하나씩 꺼내서 반복
            for (Order order : orderlist) {
                if (order.getType() == type) {
                    total += order.getTotalPrice();
                }
            }return total;

        }

        //전체 주문의 총 매출 합계 반환
        public int getTotalSales() {
        int total = 0;
        for(Order order : orderlist) {
            total += order.getTotalPrice();
        }
        return total;
        }

        //오늘 날짜를 "yyyy년 MM월 dd일" 형식으로 반환
    public String getToday() {
        LocalDate now = LocalDate.now(); //오늘 날짜 가져오기
        int year = now.getYear();
        int month = now.getMonthValue();
        int day = now.getDayOfMonth();
        return year + "년" + month + "월" + day + "일";
    }

    // 매출 보고서 텍스트 파일 출력
    public String writeReport() {
        String today = getToday();
        String reportFileName = "Report_" + today + ".txt";

        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(reportFileName), "UTF-8"))) {
            pw.println("[ Restaurant 매출 보고서 ]");
            pw.println(today);
            pw.println("--- 주문 내역 (" + orderlist.size() + "건) ---");
            for (Order order : orderlist) {
                pw.println(order.toString());
            }
            pw.println("[ 매장 판매 합계 ] " + getSalesTotal(OrderType.STORE) + "원");
            pw.println("[ 배달 판매 합계 ] " + getSalesTotal(OrderType.DELIVERY) + "원");
            pw.println("[ 총 매출 합계   ] " + getTotalSales() + "원");
            return reportFileName;
        } catch (IOException e) {
            return null;
        }
    }






}
