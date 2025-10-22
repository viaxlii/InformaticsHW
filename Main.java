public class Main {
	public static Car[] getCarByBrend(Car[] cars, String brend) {
		int count = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }

		Car[] result = new Car[count];
        int index = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equalsIgnoreCase(brend)) {
                result[index] = cars[i];
                index++;
            }
        }
        
        return result;
    }


    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int nowYear = 2025;
        int count = 0;
        for (int i = 0; i < cars.length; i++) {
            int carAge = nowYear - cars[i].getYear();
            if (cars[i].getBrand().equalsIgnoreCase(brend) && carAge > years) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (int i = 0; i < cars.length; i++) {
            int carAge = nowYear - cars[i].getYear();
            if (cars[i].getBrand().equalsIgnoreCase(brend) && carAge > years) {
                result[index] = cars[i];
                index++;
            }
        }
        
        return result;
    }


	public static void main(String[] args) {
		Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "ABC123"),
            new Car(2, "Toyota", "Corolla", 2021, "Red", 22000.0, "DEF456"),
            new Car(3, "Toyota", "RAV4", 2023, "Silver", 30000.0, "GHI789"),
            new Car(4, "Toyota", "Highlander", 2022, "White", 40000.0, "JKL012"),
            new Car(5, "Honda", "Civic", 2021, "Blue", 23000.0, "MNO345"),
            new Car(6, "Honda", "Accord", 2022, "Gray", 27000.0, "PQR678"),
            new Car(7, "Honda", "CR-V", 2023, "Green", 32000.0, "STU901"),
            new Car(8, "Audi", "A4", 2020, "Black", 35000.0, "VWX234"),
            new Car(9, "Audi", "Q5", 2021, "White", 45000.0, "YZA567"),
            new Car(10, "Audi", "A6", 2022, "Blue", 50000.0, "BCD890"),
            new Car(11, "Mercedes", "C-Class", 2021, "Silver", 48000.0, "EFG123"),
            new Car(12, "Mercedes", "E-Class", 2022, "Black", 55000.0, "HIJ456"),
            new Car(13, "Ford", "Focus", 2020, "Yellow", 20000.0, "KLM789"),
            new Car(14, "Ford", "Mustang", 2023, "Red", 42000.0, "NOP012"),
            new Car(15, "Nissan", "Altima", 2021, "Gray", 24000.0, "QRS345"),
            new Car(16, "Nissan", "Rogue", 2022, "White", 28000.0, "TUV678"),
            new Car(17, "Hyundai", "Elantra", 2020, "Blue", 21000.0, "WXY901"),
            new Car(18, "Hyundai", "Tucson", 2023, "Orange", 29000.0, "ZAB234"),
            new Car(19, "Kia", "Sportage", 2021, "Black", 26000.0, "CDE567"),
            new Car(20, "Kia", "Sorento", 2022, "Silver", 33000.0, "FGH890")
        };
	
		Car[] result = getCarByBrend(cars, "Toyota");
        	System.out.println("Toyota: " + result.length);
        for (Car car : result) {
            System.out.println(car.getId() + " " + car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }

        System.out.println(" ");

        Car[] result2 = getCarByBrendAndYearOperational(cars, "Toyota", 3);
            System.out.println("Toyota older 3: " + result2.length);
        for (Car car : result2) {
            System.out.println(car.getId() + " " + car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
	}
}
