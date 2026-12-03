package university.serviceimpl;

import university.service.ServiceProvider;
import university.service.UniversityService;

public class AverageProvider implements ServiceProvider {
    public UniversityService get() {
        return new CalculateAverage();
    }
}
