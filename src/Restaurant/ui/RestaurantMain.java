package Restaurant.ui;

import Restaurant.dto.*;
import Restaurant.service.RestaurantService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RestaurantMain {
    private Scanner sc = new Scanner(System.in);
    private RestaurantService service = new RestaurantService();

    public static void main(String[] args) {
        RestaurantMain app = new RestaurantMain();
        app.run();
    }

    public void run() {
        //프로그램 시작 시 기존 메뉴 파일 불러오기
        System.out.println(service.loadFoods());

        while (true) {
            printMenu();
            System.out.print("메인 메뉴 > ");
            int menu = readInt();

            switch (menu) {
                case 1:
                    registerFood();
                    break;
                case 2:
                    showFoods();
                    break;
                case 3:
                    order();
                    break;
                case 4:
                    showOrders();
                    break;
                case 5:
                    showSalesSummary();
                    break;
                case 0:
                    exit(); //0을 누르면 정산 및 보고서 생성 후 종료 메서드 호출
                    return;
                default:
                    System.out.println("잘못된 메뉴 번호입니다. 다시 선택해주세요.");
                    break;


            }

        }
    }

    //메뉴판 출력
    private void printMenu() {
        System.out.println("\n===== 레스토랑 매출 관리 =====");
        System.out.println("1. 메뉴 등록");
        System.out.println("2. 전체 메뉴 보기");
        System.out.println("3. 주문하기");
        System.out.println("4. 전체 주문 보기");
        System.out.println("5. 매출 현황 및 정산");
        System.out.println("0. 정산 및 종료");
        System.out.println("==============================");
    }


    // 숫자 입력 도우미 (글자를 잘못 입력했을 때 에러 방지)
        private int readInt() {
            while (true) {
                try {
                    int num = Integer.parseInt(sc.nextLine());
                    return num;
                } catch (NumberFormatException e) {
                    System.out.print("숫자만 입력해주세요 > ");
                }
            }
        }

    // 1. 메뉴 등록
    private void registerFood() {
        System.out.println("\n[ 메뉴 등록 ]");
        System.out.print("메뉴명 > ");
        String name = sc.nextLine();

        int price = 0;
        while (true) {
            System.out.print("가격 > ");
            price = readInt();

            //가격이 1원 이상인지 확인
            if(price > 0) {
                break; //1원 이상이면 반복문 탈출
            }
            System.out.println("가격은 1원 이상이어야 합니다.");
        }

        Food food = new Food(name, price);
        int foodNo = service.addFood(food);
        service.saveFoods(); // 등록 즉시 파일에 저장
        System.out.println(foodNo + "번 메뉴(" + name + ")가 등록되었습니다.");
    }

    // 2. 전체 메뉴 보기
    private void showFoods() {
        System.out.println("\n[ 전체 메뉴 목록 ]");
        ArrayList<Food> foods = service.getAllFoods();
        if (foods.isEmpty()) {
            System.out.println("등록된 메뉴가 없습니다.");
            return;
        }
        for (Food f : foods) {
            System.out.println(f.toString());
        }
    }

    // 3. 주문하기
    private void order() {
        ArrayList<Food> foods = service.getAllFoods();
        if (foods.isEmpty()) {
            System.out.println("주문할 수 있는 메뉴가 없습니다. 메뉴를 먼저 등록해주세요.");
            return;
        }

        System.out.println("\n[ 주문하기 ]");
        System.out.print("주문 구분 (1. 매장 / 2. 배달) > ");
        int typeChoice = readInt();

        Map<Food, Integer> orderedFoods = new HashMap<>();

        while (true) {
            showFoods();
            System.out.print("주문할 메뉴 번호 (주문 완료: 0) > ");
            int foodNo = readInt();

            //0번을 누르면 메뉴 담기를 종료하고 주문 완료 단계로 넘어감
            if (foodNo == 0) {
                break;
            }

            Food selectedFood = service.findFood(foodNo);
            if (selectedFood == null) {
                System.out.println("없는 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 > ");
            int count = readInt();
            if (count <= 0) {
                System.out.println("수량은 1개 이상이어야 합니다.");
                continue;
            }

            // 이미 담은 메뉴면 기존 수량에 더하기
            if (orderedFoods.containsKey(selectedFood)) {
                System.out.println("이미 주문한 메뉴입니다. 수량을 " + count + "개로 추가합니다.");
                orderedFoods.put(selectedFood, orderedFoods.get(selectedFood) + count);
            } else {
                orderedFoods.put(selectedFood, count); //새로 담기
                System.out.println(selectedFood.getFoodName() + " " + count + "개 담았습니다.");

            }
        }

        //아무것도 안 담고 0번을 눌렀다면 취소 처리
        if (orderedFoods.isEmpty()) {
            System.out.println("주문한 메뉴가 없어 주문을 취소합니다.");
            return;
        }

        //매장 또는 배달 유형에 따른 주문 객체 생성
        Order newOrder = null;
        if (typeChoice == 1) {
            System.out.print("테이블 번호 > ");
            int tableNo = readInt();
            newOrder = new StoreOrder(tableNo, orderedFoods);
        } else if (typeChoice == 2) {
            System.out.print("전화번호 > ");
            String phone = sc.nextLine();
            System.out.print("배달 주소 > ");
            String address = sc.nextLine();
            newOrder = new DeliveryOrder(phone, address, orderedFoods);
        } else {
            System.out.println("잘못된 주문 구분입니다. 주문을 취소합니다.");
            return;
        }

        //서비스에 주문을 등록하고 완료 메시지 출력
        int orderNo = service.addOrder(newOrder);
        System.out.println("주문이 완료되었습니다!");
        System.out.println(newOrder);
    }

    // 4. 전체 주문 보기
    private void showOrders() {
        System.out.println("\n[ 전체 주문 내역 ]");
        ArrayList<Order> orders = service.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("접수된 주문이 없습니다.");
            return;
        }
        for (Order o : orders) {
            System.out.println(o.toString());
        }
    }

    // 5. 매출 현황 및 정산 보기
    private void showSalesSummary() {
        System.out.println("\n[ 당일 매출 현황 및 정산 ]");
        System.out.println("매장 매출 합계: " + service.getSalesTotal(OrderType.STORE) + "원");
        System.out.println("배달 매출 합계: " + service.getSalesTotal(OrderType.DELIVERY) + "원");
        System.out.println("총 매출 합계: " + service.getTotalSales() + "원");

        String reportFile = service.writeReport();
        if (reportFile != null) {
            System.out.println(reportFile + " 파일로 매출 보고서가 저장되었습니다.");
        } else {
            System.out.println("매출 보고서 파일 저장에 실패했습니다.");
        }
    }


    // 0. 정산 및 종료
        private void exit () {
            System.out.println("\n[ 당일 매출 정산 ]");
            System.out.println("매장 매출 합계: " + service.getSalesTotal(OrderType.STORE) + "원");
            System.out.println("배달 매출 합계: " + service.getSalesTotal(OrderType.DELIVERY) + "원");
            System.out.println("총 매출 합계: " + service.getTotalSales() + "원");

            String reportFile = service.writeReport();
            if (reportFile != null) {
                System.out.println(reportFile + " 파일로 매출 보고서가 저장되었습니다.");
            } else {
                System.out.println("매출 보고서 파일 저장에 실패했습니다.");
            }
            System.out.println("프로그램을 종료합니다.");
        }


    }

