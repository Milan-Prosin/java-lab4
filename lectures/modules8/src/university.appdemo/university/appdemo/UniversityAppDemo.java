package university.appdemo;

import university.service.ServiceProvider;
import university.service.UniversityService;

import java.util.ServiceLoader;

public class UniversityAppDemo {
    public static void main(String[] args) {
        ServiceLoader<ServiceProvider> ldr = ServiceLoader.load(ServiceProvider.class);
        UniversityService uniService = null;

        for (ServiceProvider sp : ldr) {
            if (sp.get().getName().equals("calculateAverage")) {
                uniService = sp.get();
                break;
            }
        }
        if (uniService != null) {
            System.out.println("Результат обчислення середнього балу: " + uniService.calculate(90, 75));
        }

        for (ServiceProvider sp : ldr) {
            UniversityService service = sp.get();
            System.out.println("Знайдено службу " + service.getName() + ": " + service.calculate(90, 75));
        }
    }
}
