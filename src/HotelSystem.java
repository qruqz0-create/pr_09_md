class RoomBookingSystem {
    public void bookRoom(String name) {
        System.out.println("Номер забронирован для " + name);
    }

    public void cancelBooking(String name) {
        System.out.println("Бронь номера отменена для " + name);
    }
}

class RestaurantSystem {
    public void bookTable(String name) {
        System.out.println("Стол забронирован для " + name);
    }

    public void orderFood(String food) {
        System.out.println("Заказано блюдо: " + food);
    }
}

class EventManagementSystem {
    public void bookEventHall(String eventName) {
        System.out.println("Зал забронирован для мероприятия: " + eventName);
    }

    public void orderEquipment(String equipment) {
        System.out.println("Оборудование заказано: " + equipment);
    }
}

class CleaningService {
    public void scheduleCleaning(String room) {
        System.out.println("Уборка запланирована для номера: " + room);
    }

    public void cleanNow(String room) {
        System.out.println("Уборка выполнена в номере: " + room);
    }
}

class TaxiService {
    public void callTaxi(String name) {
        System.out.println("Такси вызвано для " + name);
    }
}

class HotelFacade {
    private RoomBookingSystem roomSystem = new RoomBookingSystem();
    private RestaurantSystem restaurant = new RestaurantSystem();
    private EventManagementSystem eventSystem = new EventManagementSystem();
    private CleaningService cleaning = new CleaningService();
    private TaxiService taxi = new TaxiService();

    public void fullBooking(String name) {
        roomSystem.bookRoom(name);
        restaurant.orderFood("Завтрак");
        cleaning.scheduleCleaning("101");
    }

    public void organizeEvent(String eventName, String guest) {
        eventSystem.bookEventHall(eventName);
        eventSystem.orderEquipment("Проектор");
        roomSystem.bookRoom(guest);
    }

    public void restaurantWithTaxi(String name) {
        restaurant.bookTable(name);
        taxi.callTaxi(name);
    }


    public void cancelRoom(String name) {
        roomSystem.cancelBooking(name);
    }

    public void requestCleaning(String room) {
        cleaning.cleanNow(room);
    }
}

public class HotelSystem {
    public static void main(String[] args) {
        HotelFacade hotel = new HotelFacade();

        System.out.println("=== Бронирование ===");
        hotel.fullBooking("Aruzhan");

        System.out.println("\n=== Мероприятие ===");
        hotel.organizeEvent("Конференция", "Ali");

        System.out.println("\n=== Ресторан ===");
        hotel.restaurantWithTaxi("Dana");

        System.out.println("\n=== Отмена ===");
        hotel.cancelRoom("Aruzhan");

        System.out.println("\n=== Уборка ===");
        hotel.requestCleaning("101");
    }
}