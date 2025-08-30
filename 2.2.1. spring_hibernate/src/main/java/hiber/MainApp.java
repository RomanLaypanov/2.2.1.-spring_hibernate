package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.CarService;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);
        CarService carService = context.getBean(CarService.class);

        // Создание user
        User user1 = new User("User1", "Lastname1", "user1@mail.ru");
        User user2 = new User("User2", "Lastname2", "user2@mail.ru");
        User user3 = new User("User3", "Lastname3", "user3@mail.ru");
        User user4 = new User("User4", "Lastname4", "user4@mail.ru");

        // Создание car с указанием его владельца
        Car car1 = new Car("BMW", 1235);
        car1.setOwner(user1);

        Car car2 = new Car("Mercedes-Benz", 1234);
        car2.setOwner(user2);

        Car car3 = new Car("AUDI", 1236);
        car3.setOwner(user3);

        Car car4 = new Car("Volkswagen", 1254);
        car4.setOwner(user4);


        userService.add(user1);
        userService.add(user2);
        userService.add(user3);
        userService.add(user4);

        carService.add(car1);
        carService.add(car2);
        carService.add(car3);
        carService.add(car4);

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            System.out.println();
        }

        List<Car> cars = carService.listCars();
        for (Car car : cars) {
            System.out.println("Id = " + car.getId());
            System.out.println("Model = " + car.getModel());
            System.out.println("series = " + car.getSeries());
            System.out.println("Owner = " + car.getOwner().getFirstName());
            System.out.println();
        }

        // метод для ввывода владельца по серии и моделе
        System.out.println(userService.getUserByCar("BMW", 1235).getFirstName());

        context.close();
    }
}
